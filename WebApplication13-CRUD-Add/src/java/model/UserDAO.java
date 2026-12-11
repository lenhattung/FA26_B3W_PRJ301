/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import utils.DbUtils;

/**
 *
 * @author Le Nhat Tung
 */
public class UserDAO implements IDAO<UserDTO, String> {

    // =============================================
    // Convert a single row from ResultSet to UserDTO object
    // =============================================
    private UserDTO mapRow(ResultSet rs) throws SQLException {
        UserDTO user = new UserDTO();
        user.setUserID(rs.getString("userID"));
        user.setFullName(rs.getNString("fullName")); // Use getNString for Unicode/Vietnamese
        user.setPassword(rs.getString("password"));
        user.setRoleID(rs.getString("roleID"));
        user.setStatus(rs.getBoolean("status"));
        return user;
    }

    // SELECT => chi xem du lieu => ResultSet  ==> executeQuery()
    // INSERT, UPDATE, DELETE => co lam thay doi du lieu => int -> la so dong bi thay doi => executeUpdate()
    @Override
    public boolean add(UserDTO t) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DbUtils.getConnection();

            String sql = "INSERT INTO [user]"
                    + "([userID], [fullName], [password], [roleID], [status]) "
                    + "VALUES (?, ?, ?, ?, ?)";

            ps = conn.prepareStatement(sql);

            ps.setString(1, t.getUserID());
            ps.setNString(2, t.getFullName());
            ps.setString(3, t.getPassword());
            ps.setString(4, t.getRoleID());
            ps.setBoolean(5, t.isStatus());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public boolean remove(UserDTO t) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DbUtils.getConnection();

            String sql = "UPDATE [user] SET status = ? WHERE userID = ?";

            ps = conn.prepareStatement(sql);

            ps.setBoolean(1, false);
            ps.setString(2, t.getUserID());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public boolean update(UserDTO t) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DbUtils.getConnection();

            String sql = "UPDATE [user] SET "
                    + "fullName = ?, "
                    + "password = ?, "
                    + "roleID = ?, "
                    + "status = ? "
                    + "WHERE userID = ?";

            ps = conn.prepareStatement(sql);

            ps.setNString(1, t.getFullName());
            ps.setString(2, t.getPassword());
            ps.setString(3, t.getRoleID());
            ps.setBoolean(4, t.isStatus());
            ps.setString(5, t.getUserID());

            int rowsAffected = ps.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public ArrayList<UserDTO> listAll() {
        ArrayList<UserDTO> userList = new ArrayList<>();

        String sql = "SELECT * FROM [user]";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                userList.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return userList;
    }

    @Override
    public UserDTO searchByID(String id) {
        String sql = "SELECT * FROM [user] WHERE userID = ?";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try ( ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapRow(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
