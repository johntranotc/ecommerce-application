package constant;

// Chứa tất cả tên action dùng trong MainController và JSP
public class ActionConstants {

    // =========================
    // AUTH
    // =========================
    public static final String LOGIN = "login";
    public static final String LOGOUT = "logout";

    // =========================
    // HOME / PRODUCT
    // =========================
    public static final String HOME = "home";
    public static final String LIST_PRODUCTS = "listProducts";
    public static final String VIEW_PRODUCT = "viewProduct";
    public static final String SEARCH_PRODUCTS = "searchProducts";

    // =========================
    // CART
    // =========================
    public static final String ADD_TO_CART = "addToCart";
    public static final String VIEW_CART = "viewCart";
    public static final String UPDATE_CART = "updateCart";
    public static final String REMOVE_CART_ITEM = "removeCartItem";

    // =========================
    // CHECKOUT / ORDER
    // =========================
    public static final String CHECKOUT = "checkout";

    // =========================
    // REVIEW
    // =========================
    public static final String ADD_REVIEW = "addReview";
    public static final String SEARCH_REVIEWS = "searchReviews";

    // =========================
    // SEARCH NGHIỆP VỤ
    // =========================
    public static final String SEARCH_ABANDONED_CARTS = "searchAbandonedCarts";

    private ActionConstants() {
    }
}
