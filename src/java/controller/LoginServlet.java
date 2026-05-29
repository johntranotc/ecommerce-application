package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.UserDTO;
import service.AuthService;

// Servlet xử lý đăng nhập
@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    private static final String LOGIN_PAGE = "login.jsp";
    private static final String HOME_SERVLET = "home";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String url = LOGIN_PAGE;

        try {
            // Lấy dữ liệu từ form login
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            // Gọi service để kiểm tra tài khoản
            AuthService authService = new AuthService();
            UserDTO user = authService.checkLogin(email, password);

            if (user != null) {
                // Đăng nhập thành công -> lưu session
                HttpSession session = request.getSession();
                session.setAttribute("LOGIN_USER", user);
                url = HOME_SERVLET;
            } else {
                // Sai tài khoản hoặc mật khẩu
                request.setAttribute("ERROR_MESSAGE", "Email hoặc mật khẩu không đúng!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi đăng nhập: " + e.getMessage());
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
