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

// Servlet xóa sản phẩm khỏi giỏ
@WebServlet(name = "CartRemoveServlet", urlPatterns = {"/cartRemove"})
public class CartRemoveServlet extends HttpServlet {

    private static final String CART_VIEW_SERVLET = "cartView";
    private static final String LOGIN_PAGE = "login.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = CART_VIEW_SERVLET;

        try {
            // Kiểm tra đăng nhập
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("LOGIN_USER") == null) {
                request.setAttribute("ERROR_MESSAGE", "Vui lòng đăng nhập trước!");
                url = LOGIN_PAGE;
            } else {
                UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");

                // Lấy productId cần xóa
                String productIdRaw = request.getParameter("productId");
                int productId = Integer.parseInt(productIdRaw);

                // Gọi service xóa
                CartService cartService = new CartService();
                boolean ok = cartService.removeItem(user.getUserId(), productId);

                if (ok) {
                    request.setAttribute("SUCCESS_MESSAGE", "Đã xóa sản phẩm khỏi giỏ hàng!");
                } else {
                    request.setAttribute("ERROR_MESSAGE", "Không thể xóa sản phẩm khỏi giỏ hàng!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi xóa sản phẩm khỏi giỏ: " + e.getMessage());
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
