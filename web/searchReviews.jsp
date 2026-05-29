<%@page import="java.util.List"%>
<%@page import="model.ReviewDTO"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String keyword = (String) request.getAttribute("KEYWORD");
    String rating = (String) request.getAttribute("RATING");
    List<ReviewDTO> reviewResult = (List<ReviewDTO>) request.getAttribute("REVIEW_RESULT");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");
    String infoMessage = (String) request.getAttribute("INFO_MESSAGE");

    if (keyword == null) {
        keyword = "";
    }
    if (rating == null) {
        rating = "";
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Tìm kiếm review</title>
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
                max-width:1200px;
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
                grid-template-columns:1fr 180px 140px;
                gap:12px;
            }
            .search-form input, .search-form select{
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
            .review-list{
                display:grid;
                gap:16px;
            }
            .review-item{
                background:#fff;
                border:1px solid #dbe3f0;
                border-radius:16px;
                padding:18px;
                box-shadow:0 4px 14px rgba(0,0,0,0.04);
            }
            .review-head{
                display:flex;
                justify-content:space-between;
                align-items:flex-start;
                gap:12px;
                flex-wrap:wrap;
                margin-bottom:10px;
            }
            .review-product{
                font-size:20px;
                font-weight:700;
                color:#1d4ed8;
            }
            .review-meta{
                color:#6b7280;
                font-size:14px;
                margin-top:4px;
            }
            .review-rating{
                background:#eff6ff;
                color:#1d4ed8;
                padding:8px 12px;
                border-radius:999px;
                font-weight:700;
            }
            .review-text{
                line-height:1.8;
                color:#374151;
                font-size:15px;
                margin-top:10px;
                word-break:break-word;
            }
            .flag{
                display:inline-block;
                margin-top:12px;
                background:#fee2e2;
                color:#b91c1c;
                padding:7px 10px;
                border-radius:999px;
                font-size:12px;
                font-weight:700;
            }
            .empty{
                text-align:center;
                color:#6b7280;
                padding:30px;
            }
            @media(max-width: 800px){
                .search-form{
                    grid-template-columns:1fr;
                }
            }
        </style>
    </head>
    <body>
        <div class="container">
            <div class="top">
                <h1>Tìm kiếm review</h1>
                <div class="links">
                    <a class="btn btn-soft" href="MainController?action=home">Trang chủ</a>
                    <a class="btn btn-primary" href="MainController?action=viewCart">Giỏ hàng</a>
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
                    <input type="hidden" name="action" value="searchReviews"/>

                    <input type="text" name="keyword"
                           placeholder="Nhập từ khóa review, tên sản phẩm hoặc người dùng..."
                           value="<%= keyword%>"/>

                    <select name="rating">
                        <option value="">Tất cả rating</option>
                        <option value="1" <%= "1".equals(rating) ? "selected" : ""%>>1 sao</option>
                        <option value="2" <%= "2".equals(rating) ? "selected" : ""%>>2 sao</option>
                        <option value="3" <%= "3".equals(rating) ? "selected" : ""%>>3 sao</option>
                        <option value="4" <%= "4".equals(rating) ? "selected" : ""%>>4 sao</option>
                        <option value="5" <%= "5".equals(rating) ? "selected" : ""%>>5 sao</option>
                    </select>

                    <button type="submit">Tìm kiếm</button>
                </form>
            </div>

            <div class="review-list">
                <%
                    if (reviewResult != null && !reviewResult.isEmpty()) {
                        for (ReviewDTO r : reviewResult) {
                %>
                <div class="review-item">
                    <div class="review-head">
                        <div>
                            <div class="review-product"><%= r.getProductName()%></div>
                            <div class="review-meta">
                                Người dùng: <strong><%= r.getUserFullName()%></strong>
                                | Trạng thái: <strong><%= r.getStatus()%></strong>
                                <% if (r.getCreatedTs() != null) {%>
                                | <%= r.getCreatedTs()%>
                                <% }%>
                            </div>
                        </div>
                        <div class="review-rating"><%= r.getRating()%> sao</div>
                    </div>

                    <div class="review-text">
                        <%= r.getReviewText()%>
                    </div>

                    <% if (r.isSuspicious()) { %>
                    <span class="flag">Review nghi ngờ ngắn / bất thường</span>
                    <% } %>
                </div>
                <%
                    }
                } else {
                %>
                <div class="card empty">
                    Không tìm thấy review phù hợp.
                </div>
                <%
                    }
                %>
            </div>
        </div>
    </body>
</html>