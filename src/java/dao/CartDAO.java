package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.CartDTO;
import utils.DBUtils;

public class CartDAO {

    public CartDTO getActiveCartByUserId(int userId) throws Exception {
        String sql = "SELECT cart_id, user_id, status, created_at, updated_at "
                + "FROM Carts "
                + "WHERE user_id = ? AND status = 'ACTIVE'";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new CartDTO(
                            rs.getInt("cart_id"),
                            rs.getInt("user_id"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at"),
                            rs.getTimestamp("updated_at")
                    );
                }
            }
        }
        return null;
    }

    public int createCart(int userId) throws Exception {
        String sql = "INSERT INTO Carts(user_id, status, created_at, updated_at) "
                + "VALUES(?, 'ACTIVE', GETDATE(), GETDATE())";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            int affected = ps.executeUpdate();

            if (affected > 0) {
                try ( ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        }
        return -1;
    }

    public int getOrCreateActiveCartId(int userId) throws Exception {
        CartDTO cart = getActiveCartByUserId(userId);
        if (cart != null) {
            return cart.getCartId();
        }
        return createCart(userId);
    }

    public boolean touchCart(int cartId) throws Exception {
        String sql = "UPDATE Carts SET updated_at = GETDATE() WHERE cart_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            return ps.executeUpdate() > 0;
        }
    }

    public CartDTO findCartItem(int cartId, int productId) throws Exception {
        String sql = "SELECT ci.cart_item_id, ci.cart_id, ci.product_id, ci.qty, ci.unit_price, "
                + "p.name AS product_name "
                + "FROM CartItems ci "
                + "JOIN Products p ON ci.product_id = p.product_id "
                + "WHERE ci.cart_id = ? AND ci.product_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CartDTO dto = new CartDTO();
                    dto.setCartId(rs.getInt("cart_id"));
                    dto.setCartItemId(rs.getInt("cart_item_id"));
                    dto.setProductId(rs.getInt("product_id"));
                    dto.setProductName(rs.getString("product_name"));
                    dto.setQty(rs.getInt("qty"));
                    dto.setUnitPrice(rs.getDouble("unit_price"));
                    return dto;
                }
            }
        }
        return null;
    }

    public boolean addCartItem(int cartId, int productId, int qty, double unitPrice) throws Exception {
        String sql = "INSERT INTO CartItems(cart_id, product_id, qty, unit_price, added_at) "
                + "VALUES(?, ?, ?, ?, GETDATE())";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.setDouble(4, unitPrice);

            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                touchCart(cartId);
            }
            return ok;
        }
    }

    public boolean updateCartItemQty(int cartId, int productId, int qty) throws Exception {
        String sql = "UPDATE CartItems SET qty = ? WHERE cart_id = ? AND product_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, qty);
            ps.setInt(2, cartId);
            ps.setInt(3, productId);

            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                touchCart(cartId);
            }
            return ok;
        }
    }

    public boolean removeCartItem(int cartId, int productId) throws Exception {
        String sql = "DELETE FROM CartItems WHERE cart_id = ? AND product_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);

            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                touchCart(cartId);
            }
            return ok;
        }
    }

    public List<CartDTO> getCartItemsByCartId(int cartId) throws Exception {
        List<CartDTO> list = new ArrayList<>();

        String sql = "SELECT c.cart_id, c.user_id, c.status, c.created_at, c.updated_at, "
                + "ci.cart_item_id, ci.product_id, ci.qty, ci.unit_price, "
                + "p.name AS product_name "
                + "FROM Carts c "
                + "JOIN CartItems ci ON c.cart_id = ci.cart_id "
                + "JOIN Products p ON ci.product_id = p.product_id "
                + "WHERE c.cart_id = ? "
                + "ORDER BY ci.cart_item_id DESC";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CartDTO dto = new CartDTO(
                            rs.getInt("cart_id"),
                            rs.getInt("user_id"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at"),
                            rs.getTimestamp("updated_at"),
                            rs.getInt("cart_item_id"),
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getDouble("unit_price"),
                            rs.getInt("qty")
                    );
                    list.add(dto);
                }
            }
        }
        return list;
    }

    public double calculateCartTotal(int cartId) throws Exception {
        String sql = "SELECT ISNULL(SUM(qty * unit_price), 0) AS total "
                + "FROM CartItems "
                + "WHERE cart_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total");
                }
            }
        }
        return 0;
    }

    public boolean clearCart(int cartId) throws Exception {
        String sql = "DELETE FROM CartItems WHERE cart_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            boolean ok = ps.executeUpdate() >= 0;
            touchCart(cartId);
            return ok;
        }
    }

    public boolean markCartCheckedOut(int cartId) throws Exception {
        String sql = "UPDATE Carts "
                + "SET status = 'CHECKED_OUT', updated_at = GETDATE() "
                + "WHERE cart_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<CartDTO> getAbandonedCarts(int hours) throws Exception {
        List<CartDTO> list = new ArrayList<>();

        String sql = "SELECT c.cart_id, c.user_id, c.status, c.created_at, c.updated_at, "
                + "ISNULL(SUM(ci.qty * ci.unit_price), 0) AS cart_total "
                + "FROM Carts c "
                + "LEFT JOIN CartItems ci ON c.cart_id = ci.cart_id "
                + "WHERE c.status = 'ACTIVE' "
                + "AND DATEDIFF(HOUR, c.updated_at, GETDATE()) >= ? "
                + "GROUP BY c.cart_id, c.user_id, c.status, c.created_at, c.updated_at "
                + "ORDER BY c.updated_at ASC";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hours);

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CartDTO dto = new CartDTO(
                            rs.getInt("cart_id"),
                            rs.getInt("user_id"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at"),
                            rs.getTimestamp("updated_at")
                    );
                    dto.setLineTotal(rs.getDouble("cart_total"));
                    list.add(dto);
                }
            }
        }
        return list;
    }

    // =========================
// Tìm giỏ hàng bị bỏ quên
// Điều kiện:
// - status = ACTIVE
// - updated_ts cũ hơn số giờ nhập vào
// =========================
    public List<CartDTO> searchAbandonedCarts(String hours) throws Exception {
        List<CartDTO> list = new java.util.ArrayList<>();

        java.sql.Connection conn = null;
        java.sql.PreparedStatement ps = null;
        java.sql.ResultSet rs = null;

        try {
            conn = utils.DBUtils.getConnection();

            String sql = "SELECT cart_id, user_id, status, created_ts, updated_ts "
                    + "FROM Carts "
                    + "WHERE status = 'ACTIVE' "
                    + "AND updated_ts <= DATEADD(HOUR, -?, GETDATE()) "
                    + "ORDER BY updated_ts ASC";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(hours));

            rs = ps.executeQuery();

            while (rs.next()) {
                CartDTO cart = new CartDTO();
                cart.setCartId(rs.getInt("cart_id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setStatus(rs.getString("status"));
                cart.setCreatedTs(rs.getTimestamp("created_ts"));
                cart.setUpdatedTs(rs.getTimestamp("updated_ts"));
                list.add(cart);
            }

        } finally {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                conn.close();
            }
        }

        return list;
    }
}
