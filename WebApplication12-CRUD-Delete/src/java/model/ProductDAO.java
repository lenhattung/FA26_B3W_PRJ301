package model;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import utils.DbUtils;
 
public class ProductDAO implements IDAO<ProductDTO, String> {
 
    // =============================================
    // Chuyen mot dong trong ResultSet thanh ProductDTO
    // =============================================
    private ProductDTO mapRow(ResultSet rs) throws SQLException {
        ProductDTO product = new ProductDTO();
        product.setProductID(rs.getString("productID"));
        product.setProductName(rs.getNString("productName")); // NVARCHAR (tieng Viet)
        product.setDescription(rs.getNString("description"));
        product.setPrice(rs.getDouble("price"));
        product.setQuantity(rs.getInt("quantity"));
        product.setImage(rs.getString("image"));
        product.setStatus(rs.getBoolean("status"));
        product.setCreatedAt(rs.getDate("createdAt"));
        return product;
    }
 
    @Override
    public boolean add(ProductDTO t) {
        String sql = "INSERT INTO [product] "
                + "([productID], [productName], [description], [price], "
                + "[quantity], [image], [status], [createdAt]) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            // Neu chua co ngay tao thi lay ngay hien tai
            Date createdAt = t.getCreatedAt();
            if (createdAt == null) {
                createdAt = new Date(System.currentTimeMillis());
            }
 
            ps.setString(1, t.getProductID());
            ps.setNString(2, t.getProductName());
            ps.setNString(3, t.getDescription());
            ps.setDouble(4, t.getPrice());
            ps.setInt(5, t.getQuantity());
            ps.setString(6, t.getImage());
            ps.setBoolean(7, t.isStatus());
            ps.setDate(8, createdAt);
 
            return ps.executeUpdate() > 0;
 
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 
    // Xoa mem: chi chuyen status ve false, khong xoa dong du lieu
    @Override
    public boolean remove(ProductDTO t) {
        String sql = "UPDATE [product] SET [status] = ? WHERE [productID] = ?";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            ps.setBoolean(1, false);
            ps.setString(2, t.getProductID());
 
            return ps.executeUpdate() > 0;
 
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 
    // Khong cap nhat createdAt vi ngay tao khong thay doi
    @Override
    public boolean update(ProductDTO t) {
        String sql = "UPDATE [product] SET "
                + "[productName] = ?, "
                + "[description] = ?, "
                + "[price] = ?, "
                + "[quantity] = ?, "
                + "[image] = ?, "
                + "[status] = ? "
                + "WHERE [productID] = ?";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            ps.setNString(1, t.getProductName());
            ps.setNString(2, t.getDescription());
            ps.setDouble(3, t.getPrice());
            ps.setInt(4, t.getQuantity());
            ps.setString(5, t.getImage());
            ps.setBoolean(6, t.isStatus());
            ps.setString(7, t.getProductID());
 
            return ps.executeUpdate() > 0;
 
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 
    @Override
    public ArrayList<ProductDTO> listAll() {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        String sql = "SELECT * FROM [product]";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
 
            while (rs.next()) {
                productList.add(mapRow(rs));
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        return productList;
    }
 
    @Override
    public ProductDTO searchByID(String id) {
        String sql = "SELECT * FROM [product] WHERE [productID] = ?";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            ps.setString(1, id);
 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        return null;
    }
 
    // Tim theo ten (gan dung), chi lay san pham dang hoat dong
    public ArrayList<ProductDTO> searchByName(String name) {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        // Hien thi ca san pham da bi xoa
        String sql = "SELECT * FROM [product] WHERE [productName] LIKE ?";
 
//        Khong hien thi san pham da bi xoa
//        String sql = "SELECT * FROM [product] WHERE [productName] LIKE ? AND [status] = 1";
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            // Dau % phai nam trong tham so, khong viet '%?%' trong cau SQL
            ps.setNString(1, "%" + name + "%");
 
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productList.add(mapRow(rs));
                }
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        return productList;
    }
 
    // Loc san pham dang hoat dong trong khoang gia [minPrice, maxPrice]
    public ArrayList<ProductDTO> filterByPrice(double minPrice, double maxPrice) {
        // Ten rong => LIKE '%%' => khop moi ten (tru dong co productName la NULL)
        return searchByNameAndPrice("", minPrice, maxPrice);
    }
 
    // Ket hop tim theo ten va loc theo gia, sap xep gia tang dan
    public ArrayList<ProductDTO> searchByNameAndPrice(String name, double minPrice, double maxPrice) {
        ArrayList<ProductDTO> productList = new ArrayList<>();
        String sql = "SELECT * FROM [product] "
                + "WHERE [productName] LIKE ? "
                + "AND [price] BETWEEN ? AND ? "
                + "AND [status] = 1 "
                + "ORDER BY [price] ASC";
 
        try (Connection conn = DbUtils.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
 
            String keyword = (name == null) ? "" : name.trim();
 
            ps.setNString(1, "%" + keyword + "%");
            ps.setDouble(2, minPrice);
            ps.setDouble(3, maxPrice);
 
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productList.add(mapRow(rs));
                }
            }
 
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        return productList;
    }
}
 