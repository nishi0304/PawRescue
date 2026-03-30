package PawRescue.dao;

import PawRescue.model.User;
import PawRescue.util.DBUtil;

import java.sql.*;

public class UserDAO {

    // 🔹 LOGIN METHOD
    public static User login(String email, String password) {

        try (Connection con = DBUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM users WHERE email=? AND password=?")) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("location")  // ✅ Now safe (after ALTER TABLE)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // 🔹 REGISTER METHOD
    public boolean createUser(User user) {

        String sql = "INSERT INTO users(name, email, password, role, location) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getRole());
            ps.setString(5, user.getLocation());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}