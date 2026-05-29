package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.UserDTO;
import service.ReviewService;

// Servlet thêm review cho sản phẩm
@WebServlet(name = "ReviewAddServlet", urlPatterns = {"/reviewAdd"})
public class ReviewAddServlet extends HttpServlet {

    private static final String PRODUCT_DETAIL_SERVLET = "productDetail";
    private static final String LOGIN_PAGE = "login.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Hỗ trợ tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = PRODUCT_DETAIL_SERVLET;

        try {
            // =========================
            // 1. Kiểm tra đăng nhập
            // =========================
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("LOGIN_USER") == null) {
                request.setAttribute("ERROR_MESSAGE", "Vui lòng đăng nhập trước!");
                url = LOGIN_PAGE;
            } else {
                UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");

                // =========================
                // 2. Lấy dữ liệu từ form
                // =========================
                String productIdRaw = request.getParameter("productId");
                String ratingRaw = request.getParameter("rating");
                String reviewText = request.getParameter("reviewText");

                int productId = Integer.parseInt(productIdRaw);

                // =========================
                // 3. Validate dữ liệu
                // =========================
                if (ratingRaw == null || ratingRaw.trim().isEmpty()) {
                    request.setAttribute("ERROR_MESSAGE", "Vui lòng chọn số sao!");
                    request.setAttribute("productId", productId);
                } else {
                    int rating = Integer.parseInt(ratingRaw);

                    if (rating < 1 || rating > 5) {
                        request.setAttribute("ERROR_MESSAGE", "Số sao phải từ 1 đến 5!");
                        request.setAttribute("productId", productId);
                    } else {
                        if (reviewText == null) {
                            reviewText = "";
                        }
                        reviewText = reviewText.trim();

                        if (reviewText.isEmpty()) {
                            request.setAttribute("ERROR_MESSAGE", "Nội dung review không được để trống!");
                            request.setAttribute("productId", productId);
                        } else {
                            // =========================
                            // 4. Gọi service thêm review
                            // =========================
                            ReviewService reviewService = new ReviewService();
                            boolean ok = reviewService.addReview(productId, user.getUserId(), rating, reviewText);

                            if (ok) {
                                request.setAttribute("SUCCESS_MESSAGE", "Gửi review thành công!");
                            } else {
                                request.setAttribute("ERROR_MESSAGE", "Không thể gửi review!");
                            }

                            request.setAttribute("productId", productId);
                        }
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi gửi review: " + e.getMessage());
        }

        request.getRequestDispatcher(url).forward(request, response);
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