package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.CartDTO;
import model.UserDTO;
import service.CartService;

// Servlet xem giỏ hàng
@WebServlet(name = "CartViewServlet", urlPatterns = {"/cartView"})
public class CartViewServlet extends HttpServlet {

    private static final String CART_PAGE = "cart.jsp";
    private static final String LOGIN_PAGE = "login.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = CART_PAGE;

        try {
            // Kiểm tra đăng nhập
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("LOGIN_USER") == null) {
                request.setAttribute("ERROR_MESSAGE", "Vui lòng đăng nhập trước!");
                url = LOGIN_PAGE;
            } else {
                UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");

                // Lấy dữ liệu giỏ hàng
                CartService cartService = new CartService();
                List<CartDTO> cartItems = cartService.viewCart(user.getUserId());
                double cartTotal = cartService.getCartTotal(user.getUserId());

                request.setAttribute("CART_ITEMS", cartItems);
                request.setAttribute("CART_TOTAL", cartTotal);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi xem giỏ hàng: " + e.getMessage());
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
