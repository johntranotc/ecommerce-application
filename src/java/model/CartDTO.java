package model;

import java.io.Serializable;
import java.sql.Timestamp;

public class CartDTO implements Serializable {
    private int cartId;
    private int userId;
    private String status;
    private Timestamp createdTs;
    private Timestamp updatedTs;

    // Dùng khi join CartItems + Products để hiển thị
    private int cartItemId;
    private int productId;
    private String productName;
    private double unitPrice;
    private int qty;
    private double lineTotal;

    public CartDTO() {
    }

    public CartDTO(int cartId, int userId, String status, Timestamp createdTs, Timestamp updatedTs) {
        this.cartId = cartId;
        this.userId = userId;
        this.status = status;
        this.createdTs = createdTs;
        this.updatedTs = updatedTs;
    }

    public CartDTO(int cartId, int userId, String status, Timestamp createdTs, Timestamp updatedTs,
                   int cartItemId, int productId, String productName, double unitPrice, int qty) {
        this.cartId = cartId;
        this.userId = userId;
        this.status = status;
        this.createdTs = createdTs;
        this.updatedTs = updatedTs;
        this.cartItemId = cartItemId;
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.qty = qty;
        this.lineTotal = unitPrice * qty;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedTs() {
        return createdTs;
    }

    public void setCreatedTs(Timestamp createdTs) {
        this.createdTs = createdTs;
    }

    public Timestamp getUpdatedTs() {
        return updatedTs;
    }

    public void setUpdatedTs(Timestamp updatedTs) {
        this.updatedTs = updatedTs;
    }

    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
        this.lineTotal = this.unitPrice * this.qty;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
        this.lineTotal = this.unitPrice * this.qty;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }
}