<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.List"%>
<%@page import="model.CartDTO"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<CartDTO> cartItems = (List<CartDTO>) request.getAttribute("CART_ITEMS");
    Double cartTotal = (Double) request.getAttribute("CART_TOTAL");
    String successMessage = (String) request.getAttribute("SUCCESS_MESSAGE");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");

    if (cartTotal == null) {
        cartTotal = 0.0;
    }

    DecimalFormat df = new DecimalFormat("#,###");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Giỏ hàng</title>
        <style>
            *{
                margin:0;
                padding:0;
                box-sizing:border-box;
                font-family:Arial, Helvetica, sans-serif;
            }
            body{
                background:#f5f7fb;
                color:#1f2937;
                padding:30px;
            }
            .container{
                max-width:1180px;
                margin:auto;
            }
            .topbar{
                display:flex;
                justify-content:space-between;
                align-items:center;
                gap:12px;
                flex-wrap:wrap;
                margin-bottom:22px;
            }
            .title{
                font-size:34px;
                font-weight:700;
                color:#1d4ed8;
            }
            .actions-top{
                display:flex;
                gap:10px;
                flex-wrap:wrap;
            }
            .btn{
                display:inline-block;
                text-decoration:none;
                padding:11px 16px;
                border-radius:10px;
                font-weight:700;
                border:none;
                cursor:pointer;
            }
            .btn-primary{
                background:#2563eb;
                color:#fff;
            }
            .btn-dark{
                background:#111827;
                color:#fff;
            }
            .btn-soft{
                background:#eff6ff;
                color:#1d4ed8;
                border:1px solid #dbeafe;
            }
            .message{
                padding:14px 16px;
                border-radius:12px;
                margin-bottom:16px;
                font-size:14px;
                font-weight:600;
            }
            .message.success{
                background:#f0fdf4;
                color:#166534;
                border:1px solid #bbf7d0;
            }
            .message.error{
                background:#fef2f2;
                color:#991b1b;
                border:1px solid #fecaca;
            }
            .grid{
                display:grid;
                grid-template-columns:1fr 320px;
                gap:20px;
            }
            .card{
                background:#fff;
                border-radius:18px;
                padding:22px;
                box-shadow:0 8px 24px rgba(15,23,42,0.06);
                border:1px solid #dbe3f0;
            }
            table{
                width:100%;
                border-collapse:collapse;
            }
            th{
                text-align:left;
                background:linear-gradient(135deg, #2563eb, #1d4ed8);
                color:#fff;
                padding:16px 14px;
                font-size:15px;
            }
            td{
                padding:16px 14px;
                border-bottom:1px solid #e5e7eb;
                vertical-align:middle;
            }
            tr:hover td{
                background:#eff6ff;
            }
            .product-name{
                font-weight:700;
            }
            .muted{
                color:#6b7280;
                font-size:14px;
            }
            .qty-form{
                display:flex;
                gap:8px;
                align-items:center;
                flex-wrap:wrap;
            }
            .qty-form input{
                width:80px;
                padding:9px 10px;
                border:1px solid #d1d5db;
                border-radius:8px;
            }
            .mini-btn{
                padding:9px 12px;
                border:none;
                border-radius:8px;
                cursor:pointer;
                font-weight:700;
            }
            .save-btn{
                background:#2563eb;
                color:#fff;
            }
            .remove-btn{
                background:#fee2e2;
                color:#b91c1c;
                text-decoration:none;
                display:inline-block;
            }
            .summary-title{
                font-size:24px;
                font-weight:700;
                margin-bottom:18px;
                color:#1d4ed8;
            }
            .summary-row{
                display:flex;
                justify-content:space-between;
                align-items:center;
                margin-bottom:14px;
                font-size:16px;
            }
            .summary-total{
                font-size:28px;
                font-weight:700;
                color:#2563eb;
                margin:18px 0 20px;
            }
            .checkout-btn{
                display:block;
                width:100%;
                text-align:center;
                text-decoration:none;
                background:#2563eb;
                color:#fff;
                padding:14px;
                border-radius:12px;
                font-weight:700;
            }
            .checkout-btn:hover{
                background:#1d4ed8;
            }
            .empty-box{
                text-align:center;
                padding:40px;
                color:#6b7280;
            }
            @media(max-width: 900px){
                .grid{
                    grid-template-columns:1fr;
                }
                table, thead, tbody, th, td, tr{
                    display:block;
                }
                thead{
                    display:none;
                }
                tr{
                    margin-bottom:14px;
                    background:#fff;
                    border:1px solid #e5e7eb;
                    border-radius:12px;
                    overflow:hidden;
                }
                td{
                    border-bottom:1px solid #f1f5f9;
                }
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="topbar">
                <div class="title">Giỏ hàng của bạn</div>
                <div class="actions-top">
                    <a class="btn btn-soft" href="MainController?action=home">Về trang chủ</a>
                    <a class="btn btn-dark" href="MainController?action=searchReviews">Search review</a>
                    <a class="btn btn-primary" href="MainController?action=searchAbandonedCarts">Giỏ bỏ quên</a>
                </div>
            </div>

            <% if (successMessage != null && !successMessage.trim().isEmpty()) {%>
            <div class="message success"><%= successMessage%></div>
            <% } %>

            <% if (errorMessage != null && !errorMessage.trim().isEmpty()) {%>
            <div class="message error"><%= errorMessage%></div>
            <% } %>

            <div class="grid">
                <div class="card">
                    <% if (cartItems != null && !cartItems.isEmpty()) { %>
                    <table>
                        <thead>
                            <tr>
                                <th>Sản phẩm</th>
                                <th>Đơn giá</th>
                                <th>Số lượng</th>
                                <th>Thành tiền</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (CartDTO item : cartItems) {%>
                            <tr>
                                <td>
                                    <div class="product-name"><%= item.getProductName()%></div>
                                    <div class="muted">Product ID: <%= item.getProductId()%></div>
                                </td>
                                <td><%= df.format(item.getUnitPrice())%>đ</td>
                                <td>
                                    <form class="qty-form" action="MainController" method="post">
                                        <input type="hidden" name="action" value="updateCart"/>
                                        <input type="hidden" name="productId" value="<%= item.getProductId()%>"/>
                                        <input type="number" name="qty" min="0" value="<%= item.getQty()%>" required/>
                                        <button class="mini-btn save-btn" type="submit">Lưu</button>
                                    </form>
                                </td>
                                <td><strong><%= df.format(item.getLineTotal())%>đ</strong></td>
                                <td>
                                    <a class="mini-btn remove-btn" href="MainController?action=removeCartItem&productId=<%= item.getProductId()%>">Xóa</a>
                                </td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                    <% } else { %>
                    <div class="empty-box">
                        Giỏ hàng đang trống.
                    </div>
                    <% }%>
                </div>

                <div class="card">
                    <div class="summary-title">Tóm tắt đơn hàng</div>

                    <div class="summary-row">
                        <span>Số sản phẩm</span>
                        <strong><%= cartItems != null ? cartItems.size() : 0%></strong>
                    </div>

                    <div class="summary-row">
                        <span>Khách hàng</span>
                        <strong><%= user.getFullName()%></strong>
                    </div>

                    <div class="summary-total"><%= df.format(cartTotal)%>đ</div>

                    <% if (cartItems != null && !cartItems.isEmpty()) { %>
                    <a class="checkout-btn" href="MainController?action=checkout">Tiến hành checkout</a>
                    <% } else { %>
                    <a class="checkout-btn" style="background:#9ca3af;pointer-events:none;" href="#">Giỏ hàng trống</a>
                    <% }%>
                </div>
            </div>
        </div>
    </body>
</html>