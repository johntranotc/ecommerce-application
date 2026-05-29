<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login - Project</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <style>
            *{
                margin:0;
                padding:0;
                box-sizing:border-box;
                font-family: Arial, Helvetica, sans-serif;
            }

            body{
                min-height:100vh;
                background: linear-gradient(135deg, #0f172a, #1e3a8a, #2563eb);
                display:flex;
                justify-content:center;
                align-items:center;
                padding:20px;
            }

            .login-container{
                width:100%;
                max-width:1000px;
                display:grid;
                grid-template-columns: 1fr 1fr;
                background: rgba(255,255,255,0.12);
                border-radius:20px;
                overflow:hidden;
                box-shadow: 0 20px 50px rgba(0,0,0,0.25);
                backdrop-filter: blur(10px);
            }

            .login-left{
                color:white;
                padding:60px 50px;
                display:flex;
                flex-direction:column;
                justify-content:center;
                background: rgba(255,255,255,0.08);
            }

            .login-left h1{
                font-size:40px;
                margin-bottom:15px;
                line-height:1.2;
            }

            .login-left p{
                font-size:16px;
                line-height:1.7;
                opacity:0.95;
                margin-bottom:25px;
            }

            .feature-list{
                list-style:none;
                margin-top:10px;
            }

            .feature-list li{
                margin-bottom:12px;
                font-size:15px;
            }

            .login-right{
                background:#ffffff;
                padding:50px 40px;
                display:flex;
                align-items:center;
                justify-content:center;
            }

            .form-box{
                width:100%;
                max-width:360px;
            }

            .form-box h2{
                font-size:32px;
                color:#111827;
                margin-bottom:10px;
            }

            .form-box .sub-text{
                color:#6b7280;
                margin-bottom:25px;
                font-size:14px;
            }

            .error{
                background:#fee2e2;
                color:#b91c1c;
                padding:12px 14px;
                border-radius:10px;
                margin-bottom:18px;
                font-size:14px;
                border:1px solid #fecaca;
            }

            .success{
                background:#f0fdf4;
                color:#166534;
                padding:12px 14px;
                border-radius:10px;
                margin-bottom:18px;
                font-size:14px;
                border:1px solid #bbf7d0;
            }

            .form-group{
                margin-bottom:18px;
            }

            .form-group label{
                display:block;
                margin-bottom:8px;
                color:#374151;
                font-weight:600;
                font-size:14px;
            }

            .form-group input{
                width:100%;
                padding:14px 15px;
                border:1px solid #d1d5db;
                border-radius:12px;
                outline:none;
                font-size:15px;
                transition:0.25s;
            }

            .form-group input:focus{
                border-color:#2563eb;
                box-shadow:0 0 0 3px rgba(37,99,235,0.15);
            }

            .login-btn{
                width:100%;
                padding:14px;
                border:none;
                border-radius:12px;
                background: linear-gradient(135deg, #2563eb, #1d4ed8);
                color:white;
                font-size:16px;
                font-weight:bold;
                cursor:pointer;
                transition:0.25s;
                margin-top:5px;
            }

            .login-btn:hover{
                transform:translateY(-1px);
                box-shadow:0 10px 20px rgba(37,99,235,0.25);
            }

            .footer-note{
                text-align:center;
                margin-top:18px;
                color:#6b7280;
                font-size:13px;
            }

            @media(max-width: 860px){
                .login-container{
                    grid-template-columns:1fr;
                }

                .login-left{
                    padding:35px 30px;
                }

                .login-left h1{
                    font-size:30px;
                }

                .login-right{
                    padding:35px 25px;
                }
            }
        </style>
    </head>
    <body>
        <div class="login-container">

            <div class="login-left">
                <h1>ShopCartReviewOps</h1>
                <p>
                    Hệ thống quản lý bán hàng mini theo mô hình Java Web MVC2,
                    tập trung vào CRUD, SEARCH, giỏ hàng, review và auto alert.
                </p>

                <ul class="feature-list">
                    <li>✔ Quản lý sản phẩm, danh mục, tồn kho</li>
                    <li>✔ Tìm kiếm sản phẩm và review</li>
                    <li>✔ Theo dõi giỏ hàng và đơn hàng</li>
                    <li>✔ Mở rộng alert và dashboard theo đề tài</li>
                </ul>
            </div>

            <div class="login-right">
                <div class="form-box">
                    <h2>Đăng nhập</h2>
                    <p class="sub-text">Đăng nhập để vào hệ thống Project của bạn</p>

                    <%
                        String error = (String) request.getAttribute("ERROR_MESSAGE");
                        String success = (String) request.getAttribute("SUCCESS_MESSAGE");
                        if (error != null && !error.trim().isEmpty()) {
                    %>
                    <div class="error"><%= error%></div>
                    <%
                        }
                        if (success != null && !success.trim().isEmpty()) {
                    %>
                    <div class="success"><%= success%></div>
                    <%
                        }
                    %>

                    <form action="MainController" method="post">
                        <%-- action này gửi về MainController để điều phối đăng nhập --%>
                        <input type="hidden" name="action" value="login"/>

                        <div class="form-group">
                            <label>Email</label>
                            <input type="text" name="email" placeholder="Nhập email..." required>
                        </div>

                        <div class="form-group">
                            <label>Password</label>
                            <input type="password" name="password" placeholder="Nhập mật khẩu..." required>
                        </div>

                        <button type="submit" class="login-btn">Đăng nhập</button>
                    </form>

                    <div class="footer-note">
                        Java Web MVC2 | SQL Server | NetBeans
                    </div>
                </div>
            </div>

        </div>
    </body>
</html>