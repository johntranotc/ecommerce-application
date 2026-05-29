package service;

import dao.CartDAO;
import dao.OrderDAO;
import java.util.List;
import model.CartDTO;

public class CheckoutService {

    private final CartDAO cartDAO = new CartDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    public int checkout(int userId) throws Exception {
        if (userId <= 0) {
            return -1;
        }

        int cartId = cartDAO.getOrCreateActiveCartId(userId);
        List<CartDTO> items = cartDAO.getCartItemsByCartId(cartId);

        if (items == null || items.isEmpty()) {
            return -1;
        }

        double total = 0;
        for (CartDTO item : items) {
            total += item.getLineTotal();
        }

        int orderId = orderDAO.createOrder(userId, total, "NEW");
        if (orderId <= 0) {
            return -1;
        }

        for (CartDTO item : items) {
            boolean ok = orderDAO.addOrderItem(orderId, item.getProductId(), item.getQty(), item.getUnitPrice());
            if (!ok) {
                throw new RuntimeException("Failed to insert order item for productId=" + item.getProductId());
            }
        }

        cartDAO.markCartCheckedOut(cartId);
        cartDAO.clearCart(cartId);

        return orderId;
    }
}
