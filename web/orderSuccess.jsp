<%@page import="model.UserDTO"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    Integer orderId = (Integer) request.getAttribute("ORDER_ID");
    String successMessage = (String) request.getAttribute("SUCCESS_MESSAGE");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");

    if (orderId == null) {
        orderId = 0;
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Đặt hàng thành công</title>
        <style>
            *{
                margin:0;
                padding:0;
                box-sizing:border-box;
                font-family:Arial, Helvetica, sans-serif;
            }
            body{
                min-height:100vh;
                background:linear-gradient(135deg, #dbeafe, #eff6ff);
                display:flex;
                align-items:center;
                justify-content:center;
                padding:24px;
            }
            .box{
                width:100%;
                max-width:980px;
                background:#fff;
                border-radius:28px;
                padding:48px 40px;
                box-shadow:0 20px 50px rgba(37,99,235,0.12);
                text-align:center;
                border:1px solid #dbeafe;
            }
            .icon{
                width:120px;
                height:120px;
                border-radius:50%;
                margin:0 auto 24px;
                background:#dbeafe;
                color:#2563eb;
                display:flex;
                align-items:center;
                justify-content:center;
                font-size:72px;
                font-weight:700;
            }
            .title{
                font-size:64px;
                line-height:1.1;
                font-weight:800;
                color:#2563eb;
                margin-bottom:20px;
            }
            .sub{
                font-size:22px;
                color:#374151;
                margin-bottom:10px;
            }
            .note{
                font-size:20px;
                color:#4b5563;
                margin-bottom:30px;
            }
            .note strong{
                color:#1f2937;
            }
            .order-box{
                max-width:760px;
                margin:0 auto 34px;
                background:#eff6ff;
                border:1px solid #dbeafe;
                border-radius:24px;
                padding:30px 20px;
            }
            .order-label{
                font-size:24px;
                color:#111827;
                margin-bottom:10px;
                font-weight:600;
            }
            .order-id{
                font-size:64px;
                font-weight:800;
                color:#2563eb;
            }
            .message{
                margin:0 auto 18px;
                max-width:760px;
                padding:14px 16px;
                border-radius:14px;
                font-size:15px;
                font-weight:600;
                text-align:left;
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
            .actions{
                display:flex;
                justify-content:center;
                gap:18px;
                flex-wrap:wrap;
                margin-top:10px;
            }
            .btn{
                min-width:250px;
                text-decoration:none;
                padding:18px 26px;
                border-radius:18px;
                font-size:18px;
                font-weight:800;
                display:inline-block;
            }
            .btn-primary{
                background:#2563eb;
                color:#fff;
            }
            .btn-soft{
                background:#eff6ff;
                color:#2563eb;
                border:1px solid #dbeafe;
            }
            .btn-dark{
                background:#111827;
                color:#fff;
            }
            @media(max-width: 768px){
                .title{
                    font-size:42px;
                }
                .order-id{
                    font-size:44px;
                }
                .btn{
                    min-width:100%;
                }
            }
        </style>
    </head>
    <body>
        <div class="box">
            <div class="icon">✓</div>

            <div class="title">Đặt hàng thành công</div>

            <% if (successMessage != null && !successMessage.trim().isEmpty()) {%>
            <div class="message success"><%= successMessage%></div>
            <% } %>

            <% if (errorMessage != null && !errorMessage.trim().isEmpty()) {%>
            <div class="message error"><%= errorMessage%></div>
            <% }%>

            <div class="sub">Đặt hàng thành công!</div>
            <div class="note">
                Cảm ơn <strong><%= user.getFullName()%></strong> đã trải nghiệm hệ thống.
            </div>

            <div class="order-box">
                <div class="order-label">Mã đơn hàng</div>
                <div class="order-id">#<%= orderId%></div>
            </div>

            <div class="actions">
                <a class="btn btn-primary" href="MainController?action=home">Tiếp tục mua sắm</a>
                <a class="btn btn-soft" href="MainController?action=viewCart">Xem lại giỏ hàng</a>
                <a class="btn btn-dark" href="MainController?action=searchReviews">Tìm review</a>
            </div>
        </div>
    </body>
</html>