<%-- 
    Document   : productForm.jsp
    Created on : Dec 11, 2026, 2:41:06 PM
    Author     : Le Nhat Tung
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Add Product</h1>
        <form action="MainController" method="post">
            <input type="hidden" name="action" value="AddProduct"/>
            <label>Mã sản phẩm:</label>
            <input type="text" name="productID" value="${productID}" required> ${errorProductID}<br><br>

            <label>Tên sản phẩm:</label>
            <input type="text" name="productName" value="${productName}" required><br><br>

            <label>Mô tả:</label>
            <textarea name="description" rows="4" cols="30">${description}</textarea><br><br>

            <label>Giá:</label>
            <input type="number" name="price"  value="${price}" step="0.01" min="0" required>  ${errorPrice}<br><br>

            <label>Số lượng:</label>
            <input type="number" name="quantity" value="${quantity}" min="0" required><br><br>

            <label>Hình ảnh:</label>
            <input type="text" name="image"  value="${image}"><br><br>

            <label>Trạng thái:</label>
            <input type="radio" name="status" value="true" checked> Hoạt động
            <input type="radio" name="status" value="false"> Ngừng bán<br><br>

            <input type="submit" value="Thêm sản phẩm">
            
        </form>


    </body>
</html>
