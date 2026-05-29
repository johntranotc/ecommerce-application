package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ReviewDTO;
import service.SearchService;

// Servlet xử lý tìm kiếm review
@WebServlet(name = "ReviewSearchServlet", urlPatterns = {"/reviewSearch"})
public class ReviewSearchServlet extends HttpServlet {

    private static final String SEARCH_REVIEW_PAGE = "searchReviews.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Hỗ trợ tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // =========================
            // 1. Lấy dữ liệu từ form
            // =========================
            String keyword = request.getParameter("keyword");
            String rating = request.getParameter("rating");

            // Tránh null
            if (keyword == null) {
                keyword = "";
            }
            if (rating == null) {
                rating = "";
            }

            // =========================
            // 2. Validate rating
            // Chỉ cho phép: rỗng hoặc 1..5
            // =========================
            if (!rating.isEmpty()) {
                boolean valid = rating.equals("1")
                        || rating.equals("2")
                        || rating.equals("3")
                        || rating.equals("4")
                        || rating.equals("5");

                if (!valid) {
                    rating = "";
                    request.setAttribute("ERROR_MESSAGE", "Rating không hợp lệ, hệ thống sẽ tìm tất cả.");
                }
            }

            // =========================
            // 3. Gọi service để search
            // =========================
            SearchService searchService = new SearchService();
            List<ReviewDTO> reviewResult = searchService.searchReviews(keyword.trim(), rating.trim());

            // =========================
            // 4. Đẩy dữ liệu sang JSP
            // =========================
            request.setAttribute("KEYWORD", keyword);
            request.setAttribute("RATING", rating);
            request.setAttribute("REVIEW_RESULT", reviewResult);

            if (reviewResult == null || reviewResult.isEmpty()) {
                request.setAttribute("INFO_MESSAGE", "Không tìm thấy review phù hợp.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi tìm kiếm review: " + e.getMessage());
        }

        request.getRequestDispatcher(SEARCH_REVIEW_PAGE).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
