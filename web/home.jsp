<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.List"%>
<%@page import="model.ProductDTO"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<ProductDTO> productList = (List<ProductDTO>) request.getAttribute("PRODUCT_LIST");
    String keyword = (String) request.getAttribute("KEYWORD");
    String minPrice = (String) request.getAttribute("MIN_PRICE");
    String maxPrice = (String) request.getAttribute("MAX_PRICE");
    String sort = (String) request.getAttribute("SORT");
    String successMessage = (String) request.getAttribute("SUCCESS_MESSAGE");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");

    if (keyword == null) {
        keyword = "";
    }
    if (minPrice == null) {
        minPrice = "";
    }
    if (maxPrice == null) {
        maxPrice = "";
    }
    if (sort == null || sort.trim().isEmpty()) {
        sort = "relevant";
    }

    DecimalFormat df = new DecimalFormat("#,###");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>ShopCartReviewOps</title>
        <style>
            *{
                margin:0;
                padding:0;
                box-sizing:border-box;
                font-family: Arial, Helvetica, sans-serif;
            }

            :root{
                --primary:#2563eb;
                --primary-dark:#1d4ed8;
                --primary-soft:#dbeafe;
                --primary-bg:#eff6ff;
                --text:#222;
                --muted:#666;
                --border:#dbe3f0;
                --white:#fff;
            }

            body{
                background:#f5f7fb;
                color:var(--text);
            }

            .topbar{
                background: linear-gradient(180deg, #1e3a8a, #2563eb);
                color:#fff;
                padding:10px 0 18px;
                position:sticky;
                top:0;
                z-index:1000;
                box-shadow:0 4px 12px rgba(37,99,235,0.18);
            }

            .top-inner{
                width:1200px;
                margin:0 auto;
            }

            .top-mini{
                display:flex;
                justify-content:space-between;
                align-items:center;
                font-size:14px;
                margin-bottom:16px;
            }

            .top-mini-left, .top-mini-right{
                display:flex;
                gap:18px;
                align-items:center;
                flex-wrap:wrap;
            }

            .top-mini a{
                color:#fff;
                text-decoration:none;
                font-weight:600;
            }

            .main-head{
                display:flex;
                align-items:center;
                gap:24px;
            }

            .logo{
                font-size:42px;
                font-weight:bold;
                white-space:nowrap;
            }

            .search-area{
                flex:1;
            }

            .search-box{
                background:#fff;
                border-radius:8px;
                display:flex;
                overflow:hidden;
                height:48px;
                box-shadow:0 4px 12px rgba(0,0,0,0.06);
            }

            .search-box input{
                flex:1;
                border:none;
                outline:none;
                padding:0 16px;
                font-size:16px;
            }

            .search-box button{
                width:64px;
                border:none;
                background:var(--primary);
                color:#fff;
                font-size:20px;
                cursor:pointer;
            }

            .search-box button:hover{
                background:var(--primary-dark);
            }

            .search-tags{
                margin-top:8px;
                display:flex;
                gap:16px;
                flex-wrap:wrap;
                font-size:14px;
            }

            .search-tags a{
                color:#dbeafe;
                text-decoration:none;
            }

            .account-box{
                position:relative;
                cursor:pointer;
                font-weight:bold;
                padding:10px 0 18px;
                z-index:2000;
            }

            .account-label{
                color:#fff;
                font-weight:bold;
                display:inline-block;
            }

            .account-menu{
                display:none;
                position:absolute;
                right:0;
                top:100%;
                margin-top:6px;
                width:320px;
                background:#fff;
                color:#111827;
                border-radius:14px;
                box-shadow:0 12px 30px rgba(0,0,0,0.15);
                padding:16px;
                z-index:3000;
            }

            .account-box:hover .account-menu{
                display:block;
            }

            .account-menu h4{
                margin-bottom:10px;
                color:#1e40af;
            }

            .account-menu p{
                margin:8px 0;
                font-size:14px;
            }

            .account-menu .logout-btn{
                display:block;
                width:140px;
                text-align:center;
                margin-top:12px;
                background:#111827;
                color:white;
                text-decoration:none;
                padding:12px 14px;
                border-radius:10px;
                font-weight:bold;
            }

            .page{
                width:1200px;
                margin:24px auto;
                display:grid;
                grid-template-columns:260px 1fr;
                gap:22px;
            }

            .sidebar{
                background:#fff;
                border-radius:14px;
                padding:18px;
                height:fit-content;
                box-shadow:0 4px 14px rgba(0,0,0,0.05);
                border:1px solid var(--border);
            }

            .sidebar h3{
                font-size:22px;
                margin-bottom:18px;
                color:#1e3a8a;
            }

            .filter-group{
                margin-bottom:24px;
            }

            .filter-group h4{
                font-size:16px;
                margin-bottom:12px;
                color:#444;
            }

            .filter-group input{
                width:100%;
                padding:10px 12px;
                margin-bottom:10px;
                border:1px solid #d1d5db;
                border-radius:8px;
                outline:none;
            }

            .filter-group input:focus{
                border-color:var(--primary);
                box-shadow:0 0 0 3px rgba(37,99,235,0.12);
            }

            .apply-btn, .secondary-btn, .small-btn{
                border:none;
                cursor:pointer;
                text-decoration:none;
                display:inline-block;
                text-align:center;
                font-weight:bold;
            }

            .apply-btn{
                width:100%;
                background:var(--primary);
                color:#fff;
                padding:12px;
                border-radius:10px;
            }

            .apply-btn:hover{
                background:var(--primary-dark);
            }

            .quick-links{
                display:grid;
                gap:10px;
                margin-top:18px;
            }

            .secondary-btn{
                background:#eff6ff;
                color:var(--primary-dark);
                padding:11px 12px;
                border-radius:10px;
                border:1px solid var(--border);
                font-size:14px;
            }

            .secondary-btn:hover{
                background:#dbeafe;
            }

            .content{
                min-width:0;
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

            .banner{
                background: linear-gradient(135deg, #eff6ff, #ffffff);
                border-radius:16px;
                padding:18px 20px;
                margin-bottom:18px;
                box-shadow:0 4px 14px rgba(0,0,0,0.05);
                border:1px solid var(--border);
            }

            .banner h2{
                font-size:28px;
                color:var(--primary-dark);
                margin-bottom:8px;
            }

            .sortbar{
                background:#fff;
                border-radius:14px;
                padding:16px 18px;
                margin-bottom:18px;
                display:flex;
                justify-content:space-between;
                align-items:center;
                box-shadow:0 4px 14px rgba(0,0,0,0.05);
                border:1px solid var(--border);
                gap:12px;
            }

            .sortbar-left{
                display:flex;
                gap:12px;
                align-items:center;
                flex-wrap:wrap;
            }

            .sort-chip{
                background:#f3f4f6;
                padding:10px 16px;
                border-radius:8px;
                font-size:14px;
                text-decoration:none;
                color:#111827;
                transition:0.2s;
            }

            .sort-chip:hover{
                background:#e5e7eb;
            }

            .sort-chip.active{
                background:var(--primary);
                color:#fff;
            }

            .product-grid{
                display:grid;
                grid-template-columns:repeat(4, 1fr);
                gap:16px;
            }

            .product-card{
                background:#fff;
                border-radius:14px;
                overflow:hidden;
                color:#222;
                box-shadow:0 4px 14px rgba(0,0,0,0.05);
                transition:0.2s;
                border:1px solid #e5e7eb;
            }

            .product-card:hover{
                transform:translateY(-4px);
                box-shadow:0 12px 24px rgba(37,99,235,0.12);
                border-color:var(--primary);
            }

            .product-link{
                text-decoration:none;
                color:inherit;
                display:block;
            }

            .product-image{
                height:220px;
                background:#fff;
                display:flex;
                align-items:center;
                justify-content:center;
                position:relative;
            }

            .product-image img{
                max-width:85%;
                max-height:85%;
                object-fit:contain;
            }

            .sale-badge{
                position:absolute;
                top:10px;
                left:10px;
                background:var(--primary-soft);
                color:var(--primary-dark);
                font-size:12px;
                font-weight:bold;
                padding:5px 8px;
                border-radius:6px;
            }

            .product-info{
                padding:14px;
            }

            .product-name{
                font-size:18px;
                line-height:1.5;
                min-height:54px;
                margin-bottom:10px;
            }

            .product-price{
                color:var(--primary);
                font-size:28px;
                font-weight:bold;
                margin-bottom:8px;
            }

            .product-meta{
                display:flex;
                justify-content:space-between;
                align-items:center;
                font-size:13px;
                color:#666;
                gap:8px;
            }

            .product-category{
                background:#eff6ff;
                color:var(--primary-dark);
                padding:5px 10px;
                border-radius:999px;
            }

            .product-actions{
                display:flex;
                gap:10px;
                padding:0 14px 14px;
            }

            .small-btn{
                flex:1;
                padding:10px 12px;
                border-radius:10px;
                font-size:14px;
            }

            .btn-view{
                background:#111827;
                color:#fff;
            }

            .btn-view:hover{
                background:#000;
            }

            .btn-cart{
                background:var(--primary);
                color:#fff;
            }

            .btn-cart:hover{
                background:var(--primary-dark);
            }

            .empty-box{
                background:#fff;
                border-radius:14px;
                padding:40px;
                text-align:center;
                color:#666;
                box-shadow:0 4px 14px rgba(0,0,0,0.05);
                border:1px solid var(--border);
            }

            @media(max-width: 1260px){
                .top-inner, .page{
                    width:95%;
                }
                .product-grid{
                    grid-template-columns:repeat(3, 1fr);
                }
            }

            @media(max-width: 900px){
                .page{
                    grid-template-columns:1fr;
                }
                .product-grid{
                    grid-template-columns:repeat(2, 1fr);
                }
                .main-head{
                    flex-direction:column;
                    align-items:stretch;
                }
            }

            @media(max-width: 640px){
                .product-grid{
                    grid-template-columns:1fr;
                }
                .sortbar{
                    flex-direction:column;
                    align-items:flex-start;
                }
            }
        </style>
    </head>
    <body>

        <div class="topbar">
            <div class="top-inner">
                <div class="top-mini">
                    <div class="top-mini-left">
                        <a href="MainController?action=home">Trang chủ</a>
                        <a href="MainController?action=viewCart">Giỏ hàng</a>
                        <a href="MainController?action=searchReviews">Search review</a>
                        <a href="MainController?action=searchAbandonedCarts">Giỏ bỏ quên</a>
                    </div>

                    <div class="top-mini-right">
                        <div class="account-box">
                            <span class="account-label">Xin chào, <%= user.getFullName()%></span>
                            <div class="account-menu">
                                <h4>Thông tin tài khoản</h4>
                                <p><strong>Họ tên:</strong> <%= user.getFullName()%></p>
                                <p><strong>Email:</strong> <%= user.getEmail()%></p>
                                <p><strong>Vai trò:</strong> <%= user.getRoleName()%></p>
                                <p><strong>Trạng thái:</strong> <%= user.getStatus()%></p>
                                <a class="logout-btn" href="MainController?action=logout">Logout</a>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="main-head">
                    <div class="logo">ShopCartReviewOps</div>

                    <div class="search-area">
                        <form action="MainController" method="get">
                            <input type="hidden" name="action" value="searchProducts"/>
                            <input type="hidden" name="sort" value="<%= sort%>"/>
                            <div class="search-box">
                                <input type="text" name="keyword" placeholder="Tìm sản phẩm..." value="<%= keyword%>"/>
                                <button type="submit">🔍</button>
                            </div>
                        </form>

                        <div class="search-tags">
                            <a href="MainController?action=searchProducts&keyword=iPhone&sort=<%= sort%>">iPhone</a>
                            <a href="MainController?action=searchProducts&keyword=Samsung&sort=<%= sort%>">Samsung</a>
                            <a href="MainController?action=searchProducts&keyword=Dell&sort=<%= sort%>">Dell</a>
                            <a href="MainController?action=searchProducts&keyword=Tai nghe&sort=<%= sort%>">Tai nghe</a>
                            <a href="MainController?action=searchProducts&keyword=Laptop&sort=<%= sort%>">Laptop</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <div class="page">
            <div class="sidebar">
                <h3>Bộ lọc tìm kiếm</h3>

                <form action="MainController" method="get">
                    <input type="hidden" name="action" value="searchProducts"/>
                    <input type="hidden" name="sort" value="<%= sort%>"/>

                    <div class="filter-group">
                        <h4>Từ khóa</h4>
                        <input type="text" name="keyword" placeholder="Ví dụ: iPhone" value="<%= keyword%>"/>
                    </div>

                    <div class="filter-group">
                        <h4>Khoảng giá</h4>
                        <input type="number" step="0.01" name="minPrice" placeholder="Giá từ..." value="<%= minPrice%>"/>
                        <input type="number" step="0.01" name="maxPrice" placeholder="Giá đến..." value="<%= maxPrice%>"/>
                    </div>

                    <button class="apply-btn" type="submit">Áp dụng</button>
                </form>

                <div class="quick-links">
                    <a class="secondary-btn" href="MainController?action=viewCart">Xem giỏ hàng</a>
                    <a class="secondary-btn" href="MainController?action=searchReviews">Tìm review</a>
                    <a class="secondary-btn" href="MainController?action=searchAbandonedCarts">Tìm giỏ bỏ quên</a>
                </div>
            </div>

            <div class="content">
                <% if (successMessage != null && !successMessage.trim().isEmpty()) {%>
                <div class="message success"><%= successMessage%></div>
                <% } %>

                <% if (errorMessage != null && !errorMessage.trim().isEmpty()) {%>
                <div class="message error"><%= errorMessage%></div>
                <% }%>

                <div class="banner">
                    <h2>Sản phẩm nổi bật</h2>
                    <p>
                        Tìm kiếm nhanh, xem chi tiết sản phẩm, lọc theo giá và mở rộng thêm
                        giỏ hàng, review, checkout và search nghiệp vụ theo đúng đề tài.
                    </p>
                </div>

                <div class="sortbar">
                    <div class="sortbar-left">
                        <span>Sắp xếp theo</span>

                        <a class="sort-chip <%= "relevant".equals(sort) ? "active" : ""%>"
                           href="MainController?action=searchProducts&keyword=<%= keyword%>&minPrice=<%= minPrice%>&maxPrice=<%= maxPrice%>&sort=relevant">
                            Liên quan
                        </a>

                        <a class="sort-chip <%= "newest".equals(sort) ? "active" : ""%>"
                           href="MainController?action=searchProducts&keyword=<%= keyword%>&minPrice=<%= minPrice%>&maxPrice=<%= maxPrice%>&sort=newest">
                            Mới nhất
                        </a>

                        <a class="sort-chip <%= "best_seller".equals(sort) ? "active" : ""%>"
                           href="MainController?action=searchProducts&keyword=<%= keyword%>&minPrice=<%= minPrice%>&maxPrice=<%= maxPrice%>&sort=best_seller">
                            Bán chạy
                        </a>

                        <a class="sort-chip <%= "price_asc".equals(sort) ? "active" : ""%>"
                           href="MainController?action=searchProducts&keyword=<%= keyword%>&minPrice=<%= minPrice%>&maxPrice=<%= maxPrice%>&sort=price_asc">
                            Giá tốt
                        </a>
                    </div>
                    <div><strong><%= productList != null ? productList.size() : 0%></strong> sản phẩm</div>
                </div>

                <% if (productList != null && !productList.isEmpty()) { %>
                <div class="product-grid">
                    <% for (ProductDTO p : productList) {
                            String imageUrl = "https://via.placeholder.com/260x220?text=Product";

                            if (p.getName().toLowerCase().contains("iphone")) {
                                imageUrl = "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?auto=format&fit=crop&w=500&q=80";
                            } else if (p.getName().toLowerCase().contains("samsung")) {
                                imageUrl = "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?auto=format&fit=crop&w=500&q=80";
                            } else if (p.getName().toLowerCase().contains("dell")) {
                                imageUrl = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=500&q=80";
                            } else if (p.getName().toLowerCase().contains("tai nghe")) {
                                imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=500&q=80";
                            }

                            int sale = 5 + (p.getProductId() * 3);
                            if (sale > 30)
                                sale = 30;
                    %>
                    <div class="product-card">
                        <a class="product-link" href="MainController?action=viewProduct&productId=<%= p.getProductId()%>">
                            <div class="product-image">
                                <span class="sale-badge">GIẢM <%= sale%>%</span>
                                <img src="<%= imageUrl%>" alt="<%= p.getName()%>"/>
                            </div>
                            <div class="product-info">
                                <div class="product-name"><%= p.getName()%></div>
                                <div class="product-price"><%= df.format(p.getPrice())%>đ</div>
                                <div class="product-meta">
                                    <span class="product-category"><%= p.getCategoryName()%></span>
                                    <span>Đã bán tốt</span>
                                </div>
                            </div>
                        </a>

                        <div class="product-actions">
                            <a class="small-btn btn-view" href="MainController?action=viewProduct&productId=<%= p.getProductId()%>">Chi tiết</a>
                            <a class="small-btn btn-cart" href="MainController?action=addToCart&productId=<%= p.getProductId()%>&qty=1">Thêm giỏ</a>
                        </div>
                    </div>
                    <% } %>
                </div>
                <% } else { %>
                <div class="empty-box">
                    Không có sản phẩm phù hợp với bộ lọc hiện tại.
                </div>
                <% }%>
            </div>
        </div>

    </body>
</html>