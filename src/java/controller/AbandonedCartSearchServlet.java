package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.CartDTO;
import service.SearchService;

// Servlet tìm kiếm giỏ hàng bị bỏ quên
@WebServlet(name = "AbandonedCartSearchServlet", urlPatterns = {"/abandonedCartSearch"})
public class AbandonedCartSearchServlet extends HttpServlet {

    private static final String SEARCH_ABANDONED_CART_PAGE = "searchAbandonedCarts.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Hỗ trợ tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // =========================
            // 1. Lấy số giờ từ form
            // =========================
            String hours = request.getParameter("hours");

            // Nếu rỗng thì mặc định 24 giờ
            if (hours == null || hours.trim().isEmpty()) {
                hours = "24";
            }

            // =========================
            // 2. Validate số giờ
            // =========================
            int hourValue;
            try {
                hourValue = Integer.parseInt(hours.trim());

                if (hourValue <= 0) {
                    hourValue = 24;
                    hours = "24";
                    request.setAttribute("ERROR_MESSAGE", "Số giờ phải lớn hơn 0. Hệ thống dùng mặc định 24 giờ.");
                }
            } catch (NumberFormatException e) {
                hourValue = 24;
                hours = "24";
                request.setAttribute("ERROR_MESSAGE", "Số giờ không hợp lệ. Hệ thống dùng mặc định 24 giờ.");
            }

            // =========================
            // 3. Gọi service search
            // =========================
            SearchService searchService = new SearchService();
            List<CartDTO> abandonedCarts = searchService.searchAbandonedCarts(String.valueOf(hourValue));

            // =========================
            // 4. Gửi dữ liệu sang JSP
            // =========================
            request.setAttribute("HOURS", String.valueOf(hourValue));
            request.setAttribute("ABANDONED_CARTS", abandonedCarts);

            if (abandonedCarts == null || abandonedCarts.isEmpty()) {
                request.setAttribute("INFO_MESSAGE", "Không có giỏ hàng nào bị bỏ quên theo ngưỡng hiện tại.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi tìm giỏ hàng bỏ quên: " + e.getMessage());
        }

        request.getRequestDispatcher(SEARCH_ABANDONED_CART_PAGE).forward(request, response);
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
