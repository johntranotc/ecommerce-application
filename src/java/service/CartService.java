package service;

import dao.CartDAO;
import dao.ProductDAO;
import java.util.List;
import model.CartDTO;
import model.ProductDTO;
import utils.ValidationUtils;

public class CartService {

    private final CartDAO cartDAO = new CartDAO();
    private final ProductDAO productDAO = new ProductDAO();

    public int getOrCreateCartId(int userId) throws Exception {
        return cartDAO.getOrCreateActiveCartId(userId);
    }

    public boolean addProductToCart(int userId, int productId, int qty) throws Exception {
        if (userId <= 0 || productId <= 0 || !ValidationUtils.isPositiveInt(qty)) {
            return false;
        }

        ProductDTO product = productDAO.getProductById(productId);
        if (product == null) {
            return false;
        }

        int cartId = cartDAO.getOrCreateActiveCartId(userId);
        CartDTO existing = cartDAO.findCartItem(cartId, productId);

        if (existing != null) {
            int newQty = existing.getQty() + qty;
            return cartDAO.updateCartItemQty(cartId, productId, newQty);
        }

        return cartDAO.addCartItem(cartId, productId, qty, product.getPrice().doubleValue());
    }

    public boolean updateQuantity(int userId, int productId, int qty) throws Exception {
        if (userId <= 0 || productId <= 0) {
            return false;
        }

        int cartId = cartDAO.getOrCreateActiveCartId(userId);

        if (qty <= 0) {
            return cartDAO.removeCartItem(cartId, productId);
        }

        return cartDAO.updateCartItemQty(cartId, productId, qty);
    }

    public boolean removeItem(int userId, int productId) throws Exception {
        if (userId <= 0 || productId <= 0) {
            return false;
        }
        int cartId = cartDAO.getOrCreateActiveCartId(userId);
        return cartDAO.removeCartItem(cartId, productId);
    }

    public List<CartDTO> viewCart(int userId) throws Exception {
        int cartId = cartDAO.getOrCreateActiveCartId(userId);
        return cartDAO.getCartItemsByCartId(cartId);
    }

    public double getCartTotal(int userId) throws Exception {
        int cartId = cartDAO.getOrCreateActiveCartId(userId);
        return cartDAO.calculateCartTotal(cartId);
    }

    public List<CartDTO> findAbandonedCarts(int hours) throws Exception {
        if (hours <= 0) {
            hours = 24;
        }
        return cartDAO.getAbandonedCarts(hours);
    }
}
