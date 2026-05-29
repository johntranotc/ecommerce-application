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

// Servlet tìm kiếm sản phẩm
@WebServlet(name = "ProductSearchServlet", urlPatterns = {"/productSearch"})
public class ProductSearchServlet extends HttpServlet {

    private static final String HOME_PAGE = "home.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            // Lấy dữ liệu filter từ form
            String keyword = request.getParameter("keyword");
            String minPriceRaw = request.getParameter("minPrice");
            String maxPriceRaw = request.getParameter("maxPrice");
            String sort = request.getParameter("sort");

            Double minPrice = null;
            Double maxPrice = null;

            if (minPriceRaw != null && !minPriceRaw.trim().isEmpty()) {
                minPrice = Double.valueOf(minPriceRaw.trim());
            }

            if (maxPriceRaw != null && !maxPriceRaw.trim().isEmpty()) {
                maxPrice = Double.valueOf(maxPriceRaw.trim());
            }

            if (sort == null || sort.trim().isEmpty()) {
                sort = "relevant";
            }

            // Gọi service tìm kiếm
            ProductService productService = new ProductService();
            List<ProductDTO> resultList = productService.searchProducts(keyword, minPrice, maxPrice, sort);

            // Gửi dữ liệu về JSP
            request.setAttribute("PRODUCT_LIST", resultList);
            request.setAttribute("KEYWORD", keyword == null ? "" : keyword);
            request.setAttribute("MIN_PRICE", minPriceRaw == null ? "" : minPriceRaw);
            request.setAttribute("MAX_PRICE", maxPriceRaw == null ? "" : maxPriceRaw);
            request.setAttribute("SORT", sort);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("ERROR_MESSAGE", "Lỗi tìm kiếm sản phẩm: " + e.getMessage());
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
