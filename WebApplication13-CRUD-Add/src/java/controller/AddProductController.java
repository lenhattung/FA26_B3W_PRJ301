/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ProductDAO;
import model.ProductDTO;

/**
 *
 * @author Le Nhat Tung
 */
@WebServlet(name = "AddProductController", urlPatterns = {"/AddProductController"})
public class AddProductController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String productID = request.getParameter("productID");
        request.setAttribute("productID", productID);
        
        String productName = request.getParameter("productName");
        request.setAttribute("productName", productName);
        
        String description = request.getParameter("description");
        request.setAttribute("description", description);
        
        double price = Double.parseDouble(request.getParameter("price"));
        request.setAttribute("price", price);
        
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        request.setAttribute("quantity", quantity);
        
        String image = request.getParameter("image"); // Lấy file ảnh
        request.setAttribute("image", image);
        
        boolean status = Boolean.parseBoolean(request.getParameter("status"));
        request.setAttribute("status", status);
       
        java.util.Date now = new java.util.Date();
        Date createdAt = new Date(now.getTime());
        
        ProductDAO dao = new ProductDAO();
        ProductDTO product = new ProductDTO(productID, productName, description, price, quantity, image, status, createdAt);
        
        // Cac buoc kiem tra
        boolean checkError = false;
        String errorProductID = "";
        String errorPrice="";
        if(productID.trim().isEmpty()){
            errorProductID = "Product Id can not be empty!\n";
            request.setAttribute("errorProductID", errorProductID);
            checkError = true;
        }
        if(dao.searchByID(productID)!=null){
            errorProductID += "Product Id can not be dupplicated!\n";
            request.setAttribute("errorProductID", errorProductID);
            checkError = true;
        }
        if(price<0){
            errorPrice = "Price must >=0!";
            request.setAttribute("errorPrice", errorPrice);
            checkError = true;
        }
        String url = "";
        if(!checkError){
            // Khong co loi gi het
            if(dao.add(product)){
                request.setAttribute("message", "Add product successfully!");
                url = "search.jsp";
            }else{
                url = "productForm.jsp";
                request.setAttribute("message", "Add product unsuccessful!");
            }
        }else{
            url = "productForm.jsp";
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
