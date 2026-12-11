<%-- 
    Document   : search.jsp
    Created on : Dec 3, 2026, 3:06:22 PM
    Author     : Le Nhat Tung
--%>

<%@page import="model.ProductDTO"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
        </style>
    </head>
    <body>
        <!-- Cach 1 -->
        <jsp:include page="welcome.jsp" />

        <!-- Cach 2 -->
        <!--%@include file="welcome.jsp" %-->

        <hr/>

        <a href="productForm.jsp">Add Product</a>
        <form action="MainController" methed="POST">
            <input type="hidden" name="action" value="Search"/>
            <input type="text" name="txtKeywords"  value="${txtKeywords}"/>
            <input type="submit" value="Search"/>
        </form>

        <hr/>
        
        <table border="1">
            <c:if test="${not empty productList}" >
                <thead>
                <th>productID</th>
                <th>productName</th>
                <th>description</th>
                <th>price</th>
                <th>quantity</th>
                <th>image</th>
                <th>status</th>
                <th>createdAt</th>
                <th></th>
                <th></th>
            </thead>
            <tbody>
                <c:forEach var="p" items="${productList}">
                    <tr>
                        <td>${p.productID}</td>
                        <td>${p.productName}</td>
                        <td>${p.description}</td>
                        <td>${p.price}</td>
                        <td>${p.quantity}</td>
                        <td>${p.image}</td>
                        <td>${p.status}</td>
                        <td>${p.createdAt}</td>
                        <td><a>Update</a></td>
                        <td><a href="MainController?action=Delete&txtKeywords=${txtKeywords}&productID=${p.productID}">Delete</a></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

    </c:if>
    <c:if test="${empty productList}">
        No products found matching your search!
    </c:if>

    ${message}
</body>
</html>
