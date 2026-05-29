package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.OrderDTO;
import utils.DBUtils;

public class OrderDAO {

    public int createOrder(int userId, double totalAmount, String status) throws Exception {
        String sql = "INSERT INTO Orders(user_id, total_amount, status, created_at) "
                + "VALUES(?, ?, ?, GETDATE())";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.setDouble(2, totalAmount);
            ps.setString(3, status);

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

    public boolean addOrderItem(int orderId, int productId, int qty, double unitPrice) throws Exception {
        String sql = "INSERT INTO OrderItems(order_id, product_id, qty, unit_price) "
                + "VALUES(?, ?, ?, ?)";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);
            ps.setDouble(4, unitPrice);

            return ps.executeUpdate() > 0;
        }
    }

    public OrderDTO getOrderById(int orderId) throws Exception {
        String sql = "SELECT order_id, user_id, total_amount, status, created_at "
                + "FROM Orders "
                + "WHERE order_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new OrderDTO(
                            rs.getInt("order_id"),
                            rs.getInt("user_id"),
                            rs.getDouble("total_amount"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                    );
                }
            }
        }
        return null;
    }

    public List<OrderDTO> getOrdersByUserId(int userId) throws Exception {
        List<OrderDTO> list = new ArrayList<>();

        String sql = "SELECT order_id, user_id, total_amount, status, created_at "
                + "FROM Orders "
                + "WHERE user_id = ? "
                + "ORDER BY order_id DESC";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new OrderDTO(
                            rs.getInt("order_id"),
                            rs.getInt("user_id"),
                            rs.getDouble("total_amount"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        }
        return list;
    }

    public List<OrderDTO> getOrderItems(int orderId) throws Exception {
        List<OrderDTO> list = new ArrayList<>();

        String sql = "SELECT oi.order_id, oi.product_id, oi.qty, oi.unit_price, "
                + "p.name AS product_name "
                + "FROM OrderItems oi "
                + "JOIN Products p ON oi.product_id = p.product_id "
                + "WHERE oi.order_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderDTO dto = new OrderDTO();
                    dto.setOrderId(rs.getInt("order_id"));
                    dto.setProductId(rs.getInt("product_id"));
                    dto.setQty(rs.getInt("qty"));
                    dto.setUnitPrice(rs.getDouble("unit_price"));
                    dto.setProductName(rs.getString("product_name"));
                    list.add(dto);
                }
            }
        }
        return list;
    }

    public boolean updateOrderStatus(int orderId, String status) throws Exception {
        String sql = "UPDATE Orders SET status = ? WHERE order_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        }
    }
}
