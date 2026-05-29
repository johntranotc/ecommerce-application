package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProductDTO;
import model.ReviewDTO;
import service.ProductService;
import service.ReviewService;

// Servlet xem chi tiết sản phẩm
@WebServlet(name = "ProductDetailServlet", urlPatterns = {"/productDetail"})
public class ProductDetailServlet extends HttpServlet {

    private static final String DETAIL_PAGE = "detail.jsp";
    private static final String HOME_SERVLET = "home";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = DETAIL_PAGE;

        try {
            // Ưu tiên lấy productId từ parameter
            String productIdRaw = request.getParameter("productId");

            // Nếu không có parameter thì thử lấy từ attribute
            if (productIdRaw == null || productIdRaw.trim().isEmpty()) {
                Object productIdObj = request.getAttribute("productId");
                if (productIdObj != null) {
                    productIdRaw = String.valueOf(productIdObj);
                }
            }

            if (productIdRaw == null || productIdRaw.trim().isEmpty()) {
                request.setAttribute("ERROR_MESSAGE", "Không tìm thấy sản phẩm!");
                url = HOME_SERVLET;
            } else {
                int productId = Integer.parseInt(productIdRaw);

                // Lấy sản phẩm
                ProductService productService = new ProductService();
                ProductDTO product = productService.getProductById(productId);

                if (product == null) {
                    request.setAttribute("ERROR_MESSAGE", "Sản phẩm không tồn tại!");
                    url = HOME_SERVLET;
                } else {
                    request.setAttribute("PRODUCT_DETAIL", product);

                    // Lấy danh sách review
                    ReviewService reviewService = new ReviewService();
                    List<ReviewDTO> reviewList = reviewService.getProductReviews(productId);
                    request.setAttribute("REVIEW_LIST", reviewList);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi xem chi tiết sản phẩm: " + e.getMessage());
            url = HOME_SERVLET;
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
