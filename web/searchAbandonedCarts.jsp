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

    String hours = (String) request.getAttribute("HOURS");
    List<CartDTO> abandonedCarts = (List<CartDTO>) request.getAttribute("ABANDONED_CARTS");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");
    String infoMessage = (String) request.getAttribute("INFO_MESSAGE");

    if (hours == null || hours.trim().isEmpty()) {
        hours = "24";
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Tìm kiếm giỏ hàng bị bỏ quên</title>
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
                padding:28px;
            }
            .container{
                max-width:1180px;
                margin:auto;
            }
            .top{
                display:flex;
                justify-content:space-between;
                align-items:center;
                gap:12px;
                flex-wrap:wrap;
                margin-bottom:20px;
            }
            h1{
                font-size:34px;
                color:#1d4ed8;
            }
            .links{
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
            }
            .btn-primary{
                background:#2563eb;
                color:#fff;
            }
            .btn-soft{
                background:#eff6ff;
                color:#1d4ed8;
                border:1px solid #dbeafe;
            }
            .card{
                background:#fff;
                border-radius:18px;
                padding:22px;
                box-shadow:0 8px 24px rgba(15,23,42,0.06);
                border:1px solid #dbe3f0;
                margin-bottom:18px;
            }
            .search-form{
                display:grid;
                grid-template-columns:1fr 160px;
                gap:12px;
            }
            .search-form input{
                width:100%;
                padding:13px 14px;
                border:1px solid #d1d5db;
                border-radius:10px;
                outline:none;
            }
            .search-form button{
                border:none;
                background:#2563eb;
                color:#fff;
                border-radius:10px;
                font-weight:700;
                cursor:pointer;
            }
            table{
                width:100%;
                border-collapse:collapse;
                overflow:hidden;
                border-radius:16px;
            }
            th{
                background:linear-gradient(135deg, #2563eb, #1d4ed8);
                color:#fff;
                text-align:left;
                padding:16px 14px;
                font-size:15px;
            }
            td{
                padding:16px 14px;
                border-bottom:1px solid #e5e7eb;
            }
            tr:hover td{
                background:#eff6ff;
            }
            .badge{
                display:inline-block;
                padding:6px 10px;
                border-radius:999px;
                background:#eff6ff;
                color:#1d4ed8;
                font-weight:700;
                font-size:12px;
            }
            .empty{
                text-align:center;
                color:#6b7280;
                padding:30px;
            }
            .message{
                margin-bottom:16px;
                padding:14px 16px;
                border-radius:12px;
                font-weight:600;
            }
            .message.error{
                background:#fef2f2;
                color:#b91c1c;
                border:1px solid #fecaca;
            }
            .message.info{
                background:#eff6ff;
                color:#1d4ed8;
                border:1px solid #bfdbfe;
            }
            @media(max-width: 800px){
                .search-form{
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
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="top">
                <h1>Search giỏ hàng bị bỏ quên</h1>
                <div class="links">
                    <a class="btn btn-soft" href="MainController?action=home">Trang chủ</a>
                    <a class="btn btn-primary" href="MainController?action=searchReviews">Search review</a>
                </div>
            </div>

            <% if (errorMessage != null && !errorMessage.trim().isEmpty()) {%>
            <div class="message error"><%= errorMessage%></div>
            <% } %>

            <% if (infoMessage != null && !infoMessage.trim().isEmpty()) {%>
            <div class="message info"><%= infoMessage%></div>
            <% }%>

            <div class="card">
                <form class="search-form" action="MainController" method="get">
                    <input type="hidden" name="action" value="searchAbandonedCarts"/>
                    <input type="number" name="hours" min="1" placeholder="Số giờ không cập nhật, ví dụ 24" value="<%= hours%>"/>
                    <button type="submit">Quét giỏ bỏ quên</button>
                </form>
            </div>

            <div class="card">
                <% if (abandonedCarts != null && !abandonedCarts.isEmpty()) { %>
                <table>
                    <thead>
                        <tr>
                            <th>Cart ID</th>
                            <th>User ID</th>
                            <th>Trạng thái</th>
                            <th>Created</th>
                            <th>Updated</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (CartDTO c : abandonedCarts) {%>
                        <tr>
                            <td><strong>#<%= c.getCartId()%></strong></td>
                            <td><%= c.getUserId()%></td>
                            <td><span class="badge"><%= c.getStatus()%></span></td>
                            <td><%= c.getCreatedTs()%></td>
                            <td><%= c.getUpdatedTs()%></td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
                <% } else { %>
                <div class="empty">
                    Không có giỏ hàng nào bị bỏ quên theo ngưỡng hiện tại.
                </div>
                <% }%>
            </div>
        </div>
    </body>
</html>