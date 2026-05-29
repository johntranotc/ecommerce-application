<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.List"%>
<%@page import="model.ReviewDTO"%>
<%@page import="model.ProductDTO"%>
<%@page import="model.UserDTO"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    UserDTO user = (UserDTO) session.getAttribute("LOGIN_USER");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    ProductDTO product = (ProductDTO) request.getAttribute("PRODUCT_DETAIL");
    List<ReviewDTO> reviewList = (List<ReviewDTO>) request.getAttribute("REVIEW_LIST");
    String successMessage = (String) request.getAttribute("SUCCESS_MESSAGE");
    String errorMessage = (String) request.getAttribute("ERROR_MESSAGE");

    DecimalFormat df = new DecimalFormat("#,###");

    String mainImage = "https://via.placeholder.com/700x700?text=Product";
    String thumb1 = mainImage;
    String thumb2 = mainImage;
    String thumb3 = mainImage;
    String thumb4 = mainImage;

    String brand = "Generic";
    String origin = "Hồ Chí Minh";
    String variants = "Mặc định";
    String stockText = "CÒN HÀNG";

    if (product != null) {
        String name = product.getName().toLowerCase();

        if (name.contains("iphone")) {
            mainImage = "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?auto=format&fit=crop&w=900&q=80";
            thumb1 = "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=500&q=80";
            thumb2 = "https://images.unsplash.com/photo-1580910051074-3eb694886505?auto=format&fit=crop&w=500&q=80";
            thumb3 = "https://images.unsplash.com/photo-1605236453806-6ff36851218e?auto=format&fit=crop&w=500&q=80";
            thumb4 = mainImage;
            brand = "Apple";
            origin = "Bắc Ninh";
            variants = "Blue, Midnight, Purple, Starlight";
        } else if (name.contains("samsung")) {
            mainImage = "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?auto=format&fit=crop&w=900&q=80";
            thumb1 = mainImage;
            thumb2 = mainImage;
            thumb3 = mainImage;
            thumb4 = mainImage;
            brand = "Samsung";
            origin = "Hà Nội";
            variants = "Black, White, Violet";
        } else if (name.contains("dell")) {
            mainImage = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=900&q=80";
            thumb1 = mainImage;
            thumb2 = mainImage;
            thumb3 = mainImage;
            thumb4 = mainImage;
            brand = "Dell";
            origin = "Đà Nẵng";
            variants = "8GB/256GB, 16GB/512GB";
        } else if (name.contains("tai nghe")) {
            mainImage = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80";
            thumb1 = "https://images.unsplash.com/photo-1484704849700-f032a568e944?auto=format&fit=crop&w=500&q=80";
            thumb2 = "https://images.unsplash.com/photo-1546435770-a3e426bf472b?auto=format&fit=crop&w=500&q=80";
            thumb3 = mainImage;
            thumb4 = mainImage;
            brand = "Sony / Audio";
            origin = "Hồ Chí Minh";
            variants = "Black, White";
        }
    }

    int reviewCount = reviewList != null ? reviewList.size() : 0;
    double avgRating = 0;

    if (reviewList != null && !reviewList.isEmpty()) {
        int sum = 0;
        for (ReviewDTO r : reviewList) {
            sum += r.getRating();
        }
        avgRating = (double) sum / reviewList.size();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Chi tiết sản phẩm</title>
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
                --line:#e5e7eb;
                --bg:#f5f7fb;
                --text:#111827;
                --muted:#6b7280;
            }

            body{
                background:var(--bg);
                color:var(--text);
                padding:24px;
            }

            .container{
                max-width:1400px;
                margin:auto;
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

            .card{
                background:#fff;
                border-radius:24px;
                border:1px solid #dbe3f0;
                box-shadow:0 14px 34px rgba(15,23,42,0.06);
                overflow:hidden;
                margin-bottom:24px;
            }

            .product-top{
                display:grid;
                grid-template-columns:520px 1fr;
                gap:30px;
                padding:28px;
            }

            .gallery{
                display:flex;
                flex-direction:column;
                gap:16px;
            }

            .main-image{
                width:100%;
                height:520px;
                border-radius:18px;
                border:1px solid var(--line);
                background:#fff;
                display:flex;
                align-items:center;
                justify-content:center;
                overflow:hidden;
            }

            .main-image img{
                width:100%;
                height:100%;
                object-fit:contain;
            }

            .thumbs{
                display:grid;
                grid-template-columns:repeat(4, 1fr);
                gap:12px;
            }

            .thumb{
                height:110px;
                border:2px solid #dbeafe;
                border-radius:14px;
                overflow:hidden;
                background:#fff;
            }

            .thumb img{
                width:100%;
                height:100%;
                object-fit:cover;
            }

            .info h1{
                font-size:42px;
                line-height:1.2;
                margin-bottom:14px;
            }

            .meta-line{
                display:flex;
                gap:22px;
                flex-wrap:wrap;
                font-size:16px;
                margin-bottom:18px;
            }

            .meta-line strong{
                color:var(--primary-dark);
            }

            .price-box{
                background:#eff6ff;
                border:1px solid #dbeafe;
                border-radius:16px;
                padding:20px;
                margin-bottom:18px;
            }

            .price{
                font-size:42px;
                color:var(--primary);
                font-weight:800;
            }

            .attr{
                display:grid;
                grid-template-columns:140px 1fr;
                gap:14px;
                align-items:flex-start;
                padding:12px 0;
                border-bottom:1px solid #f1f5f9;
            }

            .attr:last-child{
                border-bottom:none;
            }

            .attr-label{
                color:var(--muted);
                font-weight:600;
            }

            .chip-wrap{
                display:flex;
                flex-wrap:wrap;
                gap:10px;
            }

            .chip{
                background:#fff;
                border:1px solid #d1d5db;
                border-radius:10px;
                padding:10px 14px;
                font-weight:600;
            }

            .stock{
                color:#166534;
                font-weight:700;
            }

            .actions{
                margin-top:22px;
                display:flex;
                gap:14px;
                flex-wrap:wrap;
            }

            .btn{
                display:inline-block;
                text-decoration:none;
                border:none;
                cursor:pointer;
                padding:14px 20px;
                border-radius:14px;
                font-weight:700;
                font-size:16px;
            }

            .btn-primary{
                background:var(--primary);
                color:#fff;
            }

            .btn-primary:hover{
                background:var(--primary-dark);
            }

            .btn-outline{
                background:#fff;
                color:var(--primary);
                border:2px solid var(--primary);
            }

            .btn-dark{
                background:#111827;
                color:#fff;
            }

            .section{
                padding:28px;
            }

            .section-title{
                font-size:30px;
                color:var(--primary-dark);
                margin-bottom:18px;
            }

            .desc-box{
                background:#f9fafb;
                border:1px solid var(--line);
                border-radius:18px;
                padding:22px;
                line-height:1.9;
                font-size:16px;
                color:#374151;
            }

            .desc-box ul{
                margin-top:14px;
                padding-left:22px;
            }

            .review-summary{
                display:flex;
                align-items:center;
                gap:30px;
                flex-wrap:wrap;
                background:#fff7f7;
                border:1px solid #fde2e2;
                border-radius:18px;
                padding:22px;
                margin-bottom:20px;
            }

            .review-score{
                font-size:42px;
                color:#dc2626;
                font-weight:800;
            }

            .review-filters{
                display:flex;
                flex-wrap:wrap;
                gap:10px;
            }

            .filter-chip{
                background:#fff;
                border:1px solid #d1d5db;
                padding:10px 16px;
                border-radius:10px;
            }

            .review-form{
                display:grid;
                gap:14px;
                margin-bottom:24px;
            }

            .review-form select,
            .review-form textarea{
                width:100%;
                padding:14px;
                border:1px solid #d1d5db;
                border-radius:12px;
                outline:none;
                font-size:15px;
            }

            .review-form textarea{
                min-height:120px;
                resize:vertical;
            }

            .review-list{
                display:grid;
                gap:16px;
            }

            .review-item{
                background:#f8fafc;
                border:1px solid var(--line);
                border-radius:16px;
                padding:18px;
            }

            .review-top{
                display:flex;
                justify-content:space-between;
                align-items:flex-start;
                gap:12px;
                flex-wrap:wrap;
                margin-bottom:10px;
            }

            .review-user{
                font-weight:700;
            }

            .review-meta{
                color:var(--muted);
                font-size:14px;
                margin-top:4px;
            }

            .review-rating{
                background:#dbeafe;
                color:#1d4ed8;
                padding:7px 12px;
                border-radius:999px;
                font-weight:700;
                font-size:13px;
            }

            .review-text{
                line-height:1.8;
                color:#374151;
                word-break:break-word;
            }

            .flag{
                display:inline-block;
                margin-top:12px;
                background:#fee2e2;
                color:#b91c1c;
                padding:6px 10px;
                border-radius:999px;
                font-size:12px;
                font-weight:700;
            }

            .empty-box{
                text-align:center;
                color:#6b7280;
                padding:24px;
                background:#f8fafc;
                border:1px solid var(--line);
                border-radius:16px;
            }

            @media(max-width: 1100px){
                .product-top{
                    grid-template-columns:1fr;
                }
                .main-image{
                    height:420px;
                }
            }
        </style>
    </head>
    <body>
        <div class="container">

            <% if (successMessage != null && !successMessage.trim().isEmpty()) {%>
            <div class="message success"><%= successMessage%></div>
            <% } %>

            <% if (errorMessage != null && !errorMessage.trim().isEmpty()) {%>
            <div class="message error"><%= errorMessage%></div>
            <% } %>

            <% if (product != null) {%>
            <div class="card">
                <div class="product-top">
                    <div class="gallery">
                        <div class="main-image">
                            <img src="<%= mainImage%>" alt="<%= product.getName()%>"/>
                        </div>
                        <div class="thumbs">
                            <div class="thumb"><img src="<%= thumb1%>" alt="thumb1"/></div>
                            <div class="thumb"><img src="<%= thumb2%>" alt="thumb2"/></div>
                            <div class="thumb"><img src="<%= thumb3%>" alt="thumb3"/></div>
                            <div class="thumb"><img src="<%= thumb4%>" alt="thumb4"/></div>
                        </div>
                    </div>

                    <div class="info">
                        <h1><%= product.getName()%></h1>

                        <div class="meta-line">
                            <div><strong><%= reviewCount > 0 ? String.format("%.1f", avgRating) : "0.0"%></strong> Đánh giá</div>
                            <div><strong><%= reviewCount%></strong> Review</div>
                            <div><strong>Đã bán tốt</strong></div>
                        </div>

                        <div class="price-box">
                            <div class="price"><%= df.format(product.getPrice())%>đ</div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Danh mục</div>
                            <div><%= product.getCategoryName()%></div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Mã sản phẩm</div>
                            <div><%= product.getSku()%></div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Thương hiệu</div>
                            <div><%= brand%></div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Gửi từ</div>
                            <div><%= origin%></div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Phân loại</div>
                            <div class="chip-wrap">
                                <%
                                    String[] variantArr = variants.split(",");
                                    for (String v : variantArr) {
                                %>
                                <span class="chip"><%= v.trim()%></span>
                                <%
                                    }
                                %>
                            </div>
                        </div>

                        <div class="attr">
                            <div class="attr-label">Tình trạng</div>
                            <div class="stock"><%= stockText%></div>
                        </div>

                        <div class="actions">
                            <a class="btn btn-outline" href="MainController?action=home">Quay lại trang sản phẩm</a>
                            <a class="btn btn-dark" href="MainController?action=home">Về trang chủ</a>
                            <a class="btn btn-primary" href="MainController?action=addToCart&productId=<%= product.getProductId()%>&qty=1">Thêm vào giỏ</a>
                        </div>
                    </div>
                </div>
            </div>

            <div class="card">
                <div class="section">
                    <div class="section-title">Mô tả sản phẩm</div>
                    <div class="desc-box">
                        <p><%= product.getDescription()%></p>
                        <ul>
                            <li>Sản phẩm thuộc danh mục: <strong><%= product.getCategoryName()%></strong></li>
                            <li>Mã SKU: <strong><%= product.getSku()%></strong></li>
                            <li>Giá bán hiện tại: <strong><%= df.format(product.getPrice())%>đ</strong></li>
                            <li>Trạng thái hiển thị: <strong><%= product.getStatus()%></strong></li>
                            <li>Phù hợp cho demo chi tiết sản phẩm, giỏ hàng, review và search nghiệp vụ.</li>
                        </ul>
                    </div>
                </div>
            </div>

            <div class="card">
                <div class="section">
                    <div class="section-title">Viết review</div>

                    <form class="review-form" action="MainController" method="post">
                        <input type="hidden" name="action" value="addReview"/>
                        <input type="hidden" name="productId" value="<%= product.getProductId()%>"/>

                        <select name="rating" required>
                            <option value="">Chọn số sao</option>
                            <option value="5">5 sao</option>
                            <option value="4">4 sao</option>
                            <option value="3">3 sao</option>
                            <option value="2">2 sao</option>
                            <option value="1">1 sao</option>
                        </select>

                        <textarea name="reviewText" placeholder="Nhập nhận xét của bạn về sản phẩm..." required></textarea>

                        <button type="submit" class="btn btn-primary">Gửi review</button>
                    </form>
                </div>
            </div>

            <div class="card">
                <div class="section">
                    <div class="section-title">Đánh giá sản phẩm</div>

                    <div class="review-summary">
                        <div class="review-score"><%= reviewCount > 0 ? String.format("%.1f", avgRating) : "0.0"%> / 5</div>
                        <div class="review-filters">
                            <span class="filter-chip">Tất cả (<%= reviewCount%>)</span>
                            <span class="filter-chip">5 sao</span>
                            <span class="filter-chip">4 sao</span>
                            <span class="filter-chip">3 sao</span>
                            <span class="filter-chip">2 sao</span>
                            <span class="filter-chip">1 sao</span>
                        </div>
                    </div>

                    <% if (reviewList != null && !reviewList.isEmpty()) { %>
                    <div class="review-list">
                        <% for (ReviewDTO r : reviewList) {%>
                        <div class="review-item">
                            <div class="review-top">
                                <div>
                                    <div class="review-user"><%= r.getUserFullName()%></div>
                                    <div class="review-meta">
                                        Trạng thái: <strong><%= r.getStatus()%></strong>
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
                        <% } %>
                    </div>
                    <% } else { %>
                    <div class="empty-box">
                        Chưa có review nào cho sản phẩm này.
                    </div>
                    <% } %>
                </div>
            </div>

            <% } else { %>
            <div class="card">
                <div class="section">
                    <div class="section-title">Không tìm thấy sản phẩm</div>
                    <a class="btn btn-primary" href="MainController?action=home">Quay lại trang sản phẩm</a>
                </div>
            </div>
            <% }%>
        </div>
    </body>
</html>