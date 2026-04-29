package dao;

import model.TourPackage;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PackageDAO {

    public void addPackage(TourPackage p) {
        String sql = "INSERT INTO packages(name,destination,price,duration) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDestination());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getDuration());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<TourPackage> getAllPackages() {
        List<TourPackage> list = new ArrayList<>();
        String sql = "SELECT * FROM packages";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                TourPackage p = new TourPackage();
                p.setId(rs.getInt("id"));

                list.add(new TourPackage(
                        rs.getString("name"),
                        rs.getString("destination"),
                        rs.getDouble("price"),
                        rs.getInt("duration")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void deletePackage(int id) {
        String sql = "DELETE FROM packages WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}