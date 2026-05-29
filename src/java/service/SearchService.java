package service;

import dao.CartDAO;
import dao.ProductDAO;
import dao.ReviewDAO;
import java.util.List;
import model.CartDTO;
import model.ProductDTO;
import model.ReviewDTO;
import utils.ValidationUtils;

// Service xử lý các chức năng search
public class SearchService {

    // DAO dùng để truy vấn dữ liệu
    private final ProductDAO productDAO = new ProductDAO();
    private final ReviewDAO reviewDAO = new ReviewDAO();
    private final CartDAO cartDAO = new CartDAO();

    // =========================
    // Tìm kiếm sản phẩm theo:
    // - từ khóa
    // - giá nhỏ nhất
    // - giá lớn nhất
    // =========================
    public List<ProductDTO> searchProducts(String keyword, String minPrice, String maxPrice) throws Exception {
        Double min = null;
        Double max = null;

        // Parse giá tối thiểu
        if (!ValidationUtils.isEmpty(minPrice)) {
            min = ValidationUtils.parseDoubleSafe(minPrice, -1);
            if (min != null && min < 0) {
                min = null;
            }
        }

        // Parse giá tối đa
        if (!ValidationUtils.isEmpty(maxPrice)) {
            max = ValidationUtils.parseDoubleSafe(maxPrice, -1);
            if (max != null && max < 0) {
                max = null;
            }
        }

        // Gọi DAO để search
        return productDAO.searchProducts(keyword, min, max);
    }

    // =========================
    // Tìm kiếm review theo:
    // - từ khóa
    // - rating
    // =========================
    public List<ReviewDTO> searchReviews(String keyword, String ratingStr) throws Exception {
        Integer rating = null;

        // Parse rating từ String sang Integer
        if (!ValidationUtils.isEmpty(ratingStr)) {
            int parsed = ValidationUtils.parseIntSafe(ratingStr, 0);
            if (parsed > 0) {
                rating = parsed;
            }
        }

        // Gọi DAO để search
        return reviewDAO.searchReviews(keyword, rating);
    }

    // =========================
    // Tìm kiếm giỏ hàng bị bỏ quên
    // Nếu hours không hợp lệ thì mặc định 24
    // =========================
    public List<CartDTO> searchAbandonedCarts(String hoursStr) throws Exception {
        int hours = ValidationUtils.parseIntSafe(hoursStr, 24);

        if (hours <= 0) {
            hours = 24;
        }

        // Gọi DAO lấy danh sách cart bỏ quên
        return cartDAO.getAbandonedCarts(hours);
    }
}
