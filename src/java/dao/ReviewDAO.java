package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.ReviewDTO;
import utils.DBUtils;
import utils.ValidationUtils;

public class ReviewDAO {

    // =========================
    // Tạo review mới
    // =========================
    public boolean createReview(ReviewDTO review) throws Exception {
        String sql = "INSERT INTO Reviews(product_id, user_id, rating, review_text, status, created_at) "
                + "VALUES(?, ?, ?, ?, ?, GETDATE())";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, review.getProductId());
            ps.setInt(2, review.getUserId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getReviewText());
            ps.setString(5, review.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    // =========================
    // Lấy review theo productId
    // =========================
    public List<ReviewDTO> getReviewsByProductId(int productId) throws Exception {
        List<ReviewDTO> list = new ArrayList<>();

        String sql = "SELECT r.review_id, r.product_id, r.user_id, r.rating, r.review_text, r.status, r.created_at, "
                + "u.full_name, p.name AS product_name "
                + "FROM Reviews r "
                + "JOIN Users u ON r.user_id = u.user_id "
                + "JOIN Products p ON r.product_id = p.product_id "
                + "WHERE r.product_id = ? "
                + "ORDER BY r.review_id DESC";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ReviewDTO dto = mapReview(rs);
                    dto.setSuspicious(ValidationUtils.isSuspiciousReviewText(dto.getReviewText()));
                    list.add(dto);
                }
            }
        }

        return list;
    }

    // =========================
    // Search review theo keyword + rating
    // - keyword có thể rỗng
    // - rating có thể null
    // =========================
    public List<ReviewDTO> searchReviews(String keyword, Integer rating) throws Exception {
        List<ReviewDTO> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT r.review_id, r.product_id, r.user_id, r.rating, r.review_text, r.status, r.created_at, ");
        sql.append("u.full_name, p.name AS product_name ");
        sql.append("FROM Reviews r ");
        sql.append("JOIN Users u ON r.user_id = u.user_id ");
        sql.append("JOIN Products p ON r.product_id = p.product_id ");
        sql.append("WHERE 1=1 ");

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (r.review_text LIKE ? OR p.name LIKE ? OR u.full_name LIKE ?) ");
        }

        if (rating != null && rating > 0) {
            sql.append("AND r.rating = ? ");
        }

        sql.append("ORDER BY r.created_at DESC");

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int index = 1;

            if (keyword != null && !keyword.trim().isEmpty()) {
                String like = "%" + keyword.trim() + "%";
                ps.setString(index++, like);
                ps.setString(index++, like);
                ps.setString(index++, like);
            }

            if (rating != null && rating > 0) {
                ps.setInt(index++, rating);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ReviewDTO dto = mapReview(rs);
                    dto.setSuspicious(ValidationUtils.isSuspiciousReviewText(dto.getReviewText()));
                    list.add(dto);
                }
            }
        }

        return list;
    }

    // =========================
    // Lấy review tiêu cực trong N ngày gần đây
    // =========================
    public List<ReviewDTO> getNegativeReviewsByDays(int days) throws Exception {
        List<ReviewDTO> list = new ArrayList<>();

        String sql = "SELECT r.review_id, r.product_id, r.user_id, r.rating, r.review_text, r.status, r.created_at, "
                + "u.full_name, p.name AS product_name "
                + "FROM Reviews r "
                + "JOIN Users u ON r.user_id = u.user_id "
                + "JOIN Products p ON r.product_id = p.product_id "
                + "WHERE r.rating <= 2 "
                + "AND DATEDIFF(DAY, r.created_at, GETDATE()) <= ? "
                + "ORDER BY r.created_at DESC";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, days);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ReviewDTO dto = mapReview(rs);
                    dto.setSuspicious(ValidationUtils.isSuspiciousReviewText(dto.getReviewText()));
                    list.add(dto);
                }
            }
        }

        return list;
    }

    // =========================
    // Lấy danh sách review nghi ngờ spam / quá ngắn
    // =========================
    public List<ReviewDTO> getSuspiciousReviews() throws Exception {
        List<ReviewDTO> all = searchReviews(null, null);
        List<ReviewDTO> suspicious = new ArrayList<>();

        for (ReviewDTO r : all) {
            if (ValidationUtils.isSuspiciousReviewText(r.getReviewText())) {
                r.setSuspicious(true);
                suspicious.add(r);
            }
        }

        return suspicious;
    }

    // =========================
    // Cập nhật trạng thái review
    // =========================
    public boolean updateReviewStatus(int reviewId, String status) throws Exception {
        String sql = "UPDATE Reviews SET status = ? WHERE review_id = ?";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, reviewId);

            return ps.executeUpdate() > 0;
        }
    }

    // =========================
    // Map dữ liệu từ ResultSet sang ReviewDTO
    // =========================
    private ReviewDTO mapReview(ResultSet rs) throws Exception {
        ReviewDTO dto = new ReviewDTO(
                rs.getInt("review_id"),
                rs.getInt("product_id"),
                rs.getInt("user_id"),
                rs.getInt("rating"),
                rs.getString("review_text"),
                rs.getString("status"),
                rs.getTimestamp("created_at")
        );

        dto.setUserFullName(rs.getString("full_name"));
        dto.setProductName(rs.getString("product_name"));

        return dto;
    }
}