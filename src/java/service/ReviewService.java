package service;

import dao.ReviewDAO;
import java.util.List;
import model.ReviewDTO;
import utils.ValidationUtils;

public class ReviewService {

    private final ReviewDAO reviewDAO = new ReviewDAO();

    public boolean addReview(int productId, int userId, int rating, String reviewText) throws Exception {
        if (productId <= 0 || userId <= 0) {
            return false;
        }
        if (!ValidationUtils.isValidRating(rating)) {
            return false;
        }

        ReviewDTO dto = new ReviewDTO();
        dto.setProductId(productId);
        dto.setUserId(userId);
        dto.setRating(rating);
        dto.setReviewText(reviewText);

        if (ValidationUtils.isSuspiciousReviewText(reviewText)) {
            dto.setStatus("FLAGGED");
        } else {
            dto.setStatus("VISIBLE");
        }

        return reviewDAO.createReview(dto);
    }

    public List<ReviewDTO> getProductReviews(int productId) throws Exception {
        return reviewDAO.getReviewsByProductId(productId);
    }

    public List<ReviewDTO> searchReviews(String keyword, Integer rating) throws Exception {
        return reviewDAO.searchReviews(keyword, rating);
    }

    public List<ReviewDTO> getNegativeReviewsByDays(int days) throws Exception {
        return reviewDAO.getNegativeReviewsByDays(days);
    }

    public List<ReviewDTO> getSuspiciousReviews() throws Exception {
        return reviewDAO.getSuspiciousReviews();
    }

    public boolean moderateReview(int reviewId, String status) throws Exception {
        return reviewDAO.updateReviewStatus(reviewId, status);
    }
}
