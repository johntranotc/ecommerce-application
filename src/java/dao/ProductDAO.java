package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.ProductDTO;
import utils.DBUtils;

public class ProductDAO {

    public List<ProductDTO> getAllActiveProducts() throws Exception {
        List<ProductDTO> list = new ArrayList<>();

        String sql = "SELECT p.product_id, p.category_id, c.category_name, p.sku, p.name, "
                + "p.description, p.price, p.status, p.created_at "
                + "FROM Products p "
                + "JOIN Categories c ON p.category_id = c.category_id "
                + "WHERE p.status = 'ACTIVE' "
                + "ORDER BY p.product_id DESC";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new ProductDTO(
                        rs.getInt("product_id"),
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getString("sku"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getBigDecimal("price"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at")
                ));
            }
        }

        return list;
    }

    public ProductDTO getProductById(int productId) throws Exception {
        String sql = "SELECT p.product_id, p.category_id, c.category_name, p.sku, p.name, "
                + "p.description, p.price, p.status, p.created_at "
                + "FROM Products p "
                + "JOIN Categories c ON p.category_id = c.category_id "
                + "WHERE p.product_id = ?";

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new ProductDTO(
                            rs.getInt("product_id"),
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getString("sku"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getBigDecimal("price"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                    );
                }
            }
        }

        return null;
    }

    public List<ProductDTO> searchProducts(String keyword, Double minPrice, Double maxPrice) throws Exception {
        return searchProducts(keyword, minPrice, maxPrice, "relevant");
    }

    public List<ProductDTO> searchProducts(String keyword, Double minPrice, Double maxPrice, String sort) throws Exception {
        List<ProductDTO> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT p.product_id, p.category_id, c.category_name, p.sku, p.name, ");
        sql.append("p.description, p.price, p.status, p.created_at ");
        sql.append("FROM Products p ");
        sql.append("JOIN Categories c ON p.category_id = c.category_id ");
        sql.append("WHERE p.status = 'ACTIVE' ");

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND p.name LIKE ? ");
            params.add("%" + keyword.trim() + "%");
        }

        if (minPrice != null) {
            sql.append("AND p.price >= ? ");
            params.add(minPrice);
        }

        if (maxPrice != null) {
            sql.append("AND p.price <= ? ");
            params.add(maxPrice);
        }

        if ("newest".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY p.created_at DESC, p.product_id DESC ");
        } else if ("price_asc".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY p.price ASC, p.product_id DESC ");
        } else if ("best_seller".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY p.product_id DESC ");
        } else {
            sql.append("ORDER BY p.product_id DESC ");
        }

        try ( Connection conn = DBUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object value = params.get(i);
                if (value instanceof String) {
                    ps.setString(i + 1, (String) value);
                } else if (value instanceof Double) {
                    ps.setDouble(i + 1, (Double) value);
                }
            }

            try ( ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ProductDTO(
                            rs.getInt("product_id"),
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getString("sku"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getBigDecimal("price"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        }

        return list;
    }
}
