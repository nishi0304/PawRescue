package PawRescue.dao;

import PawRescue.model.Case;
import PawRescue.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CaseDAO {

    // Insert new case
    public boolean insertCase(Case c) {

        String sql = "INSERT INTO cases(reporter_user_id, description, location_details, image_path, latitude, longitude, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getReporterUserId());
            ps.setString(2, c.getDescription());
            ps.setString(3, c.getLocationDetails());
            ps.setString(4, c.getImagePath());
            ps.setString(5, c.getLatitude());
            ps.setString(6, c.getLongitude());
            ps.setString(7, "PENDING");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get all cases reported by a specific user
    public List<Case> getCasesByUser(int userId) {

        List<Case> caseList = new ArrayList<>();

        String sql = "SELECT * FROM cases WHERE reporter_user_id = ?";

        try (Connection con = DBUtil.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Case c = new Case(
                        rs.getInt("case_id"),
                        rs.getInt("reporter_user_id"),
                        rs.getString("description"),
                        rs.getString("location_details"),
                        rs.getString("image_path"),
                        rs.getTimestamp("report_date"),
                        rs.getString("status"),
                        rs.getInt("assigned_partner_id"),
                        rs.getString("latitude"),
                        rs.getString("longitude")
                );

                caseList.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return caseList;
    }
}