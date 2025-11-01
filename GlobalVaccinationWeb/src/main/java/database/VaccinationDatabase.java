package database;

import model.VaccinationRecord;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VaccinationDatabase {
    public List<VaccinationRecord> getAllRecords() {
        List<VaccinationRecord> list = new ArrayList<>();
        String sql = "SELECT country, region, antigen, year, coverage FROM Vaccination";
        try (Connection conn = DBConnection.connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new VaccinationRecord(
                    rs.getString("country"),
                    rs.getString("region"),
                    rs.getString("antigen"),
                    rs.getInt("year"),
                    rs.getDouble("coverage")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
