package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProductDTO;
import service.ProductService;

// Servlet load trang chủ và danh sách sản phẩm
@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    private static final String HOME_PAGE = "home.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // Lấy toàn bộ sản phẩm đang active
            ProductService productService = new ProductService();
            List<ProductDTO> productList = productService.getAllActiveProducts();

            // Đẩy dữ liệu sang JSP
            request.setAttribute("PRODUCT_LIST", productList);
            request.setAttribute("KEYWORD", "");
            request.setAttribute("MIN_PRICE", "");
            request.setAttribute("MAX_PRICE", "");
            request.setAttribute("SORT", "relevant");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi tải trang chủ: " + e.getMessage());
        }

        request.getRequestDispatcher(HOME_PAGE).forward(request, response);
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
