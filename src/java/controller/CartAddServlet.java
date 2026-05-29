package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.UserDTO;
import service.CartService;

// Servlet thêm sản phẩm vào giỏ
@WebServlet(name = "CartAddServlet", urlPatterns = {"/cartAdd"})
public class CartAddServlet extends HttpServlet {

    private static final String CART_VIEW_SERVLET = "cartView";
    private static final String LOGIN_PAGE = "login.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = CART_VIEW_SERVLET;

        try {
            // Kiểm tra người dùng đã đăng nhập chưa
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("LOGIN_USER") == null) {
                request.setAttribute("ERROR_MESSAGE", "Vui lòng đăng nhập trước!");
                url = LOGIN_PAGE;
            } else {
                UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");

                // Lấy dữ liệu sản phẩm cần thêm
                String productIdRaw = request.getParameter("productId");
                String qtyRaw = request.getParameter("qty");

                int productId = Integer.parseInt(productIdRaw);
                int qty = 1;

                if (qtyRaw != null && !qtyRaw.trim().isEmpty()) {
                    qty = Integer.parseInt(qtyRaw);
                }

                // Gọi service thêm vào giỏ
                CartService cartService = new CartService();
                boolean ok = cartService.addProductToCart(user.getUserId(), productId, qty);

                if (ok) {
                    request.setAttribute("SUCCESS_MESSAGE", "Đã thêm sản phẩm vào giỏ hàng!");
                } else {
                    request.setAttribute("ERROR_MESSAGE", "Không thể thêm sản phẩm vào giỏ hàng!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi thêm giỏ hàng: " + e.getMessage());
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
