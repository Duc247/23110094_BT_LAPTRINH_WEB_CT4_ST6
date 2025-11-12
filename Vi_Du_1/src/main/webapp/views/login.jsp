<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <title>Đăng nhập</title>
</head>
<body>
  <h2>Đăng nhập</h2>

  <!-- nếu muốn hiện thông báo -->
  <div style="color:red"><%= request.getAttribute("alert") == null ? "" : request.getAttribute("alert") %></div>

  <!-- CHÚ Ý: action /login (chữ thường) -->
  <form action="<%= request.getContextPath() %>/login" method="post">
    <label>Tên đăng nhập / Email</label><br/>
    <input type="text" name="username" required /><br/><br/>

    <label>Mật khẩu</label><br/>
    <input type="password" name="password" required /><br/><br/>

    <label><input type="checkbox" name="remember" /> Ghi nhớ đăng nhập</label><br/><br/>

    <button type="submit">Đăng nhập</button>
  </form>
</body>
</html>
