package controller;

import constant.ActionConstants;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "MainController", urlPatterns = {"/MainController"})
public class MainController extends HttpServlet {

    private static final String DEFAULT_SERVLET = "login";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");

        String servletPath = DEFAULT_SERVLET;

        try {

            if (action == null || action.trim().isEmpty()) {
                servletPath = DEFAULT_SERVLET;

            } else if (ActionConstants.LOGIN.equals(action)) {

                servletPath = "login";

            } else if (ActionConstants.LOGOUT.equals(action)) {

                servletPath = "logout";

            } else if (ActionConstants.HOME.equals(action)) {

                servletPath = "home";

            } else if (ActionConstants.LIST_PRODUCTS.equals(action)) {

                servletPath = "home";

            } else if (ActionConstants.VIEW_PRODUCT.equals(action)) {

                servletPath = "productDetail";

            } else if (ActionConstants.SEARCH_PRODUCTS.equals(action)) {

                servletPath = "productSearch";

            } else if (ActionConstants.ADD_TO_CART.equals(action)) {

                servletPath = "cartAdd";

            } else if (ActionConstants.VIEW_CART.equals(action)) {

                servletPath = "cartView";

            } else if (ActionConstants.UPDATE_CART.equals(action)) {

                servletPath = "cartUpdate";

            } else if (ActionConstants.REMOVE_CART_ITEM.equals(action)) {

                servletPath = "cartRemove";

            } else if (ActionConstants.CHECKOUT.equals(action)) {

                servletPath = "checkout";

            } else if (ActionConstants.ADD_REVIEW.equals(action)) {

                servletPath = "reviewAdd";

            } else if (ActionConstants.SEARCH_REVIEWS.equals(action)) {

                servletPath = "reviewSearch";

            } else if (ActionConstants.SEARCH_ABANDONED_CARTS.equals(action)) {
                // Tìm giỏ hàng bị bỏ quên
                servletPath = "abandonedCartSearch";

            } else {

                servletPath = DEFAULT_SERVLET;
            }

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("ERROR_MESSAGE", "Lỗi điều hướng: " + e.getMessage());

            servletPath = DEFAULT_SERVLET;
        }

        RequestDispatcher rd = request.getRequestDispatcher(servletPath);
        rd.forward(request, response);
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

    @Override
    public String getServletInfo() {
        return "Main Controller - chỉ điều phối request";
    }
}
