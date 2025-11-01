package app;

import database.DBConnection;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ExportVaccinationJson {
    public static void main(String[] args) {
        String outputPath = "src/main/resources/web/data/vaccination.json";

        try (Connection conn = DBConnection.connect();
             Statement stmt = conn.createStatement()) {
            String sql = """
                    SELECT 
                        it.description AS infection_type,
                        v.antigen AS antigen_code,
                        a.name AS antigen_name,
                        c.name AS country,
                        r.region AS region,
                        v.year AS year,
                        v.target_num AS target_number,
                        v.doses AS doses,
                        v.coverage AS coverage
                    FROM Vaccination v
                    JOIN Infection_Type it ON v.inf_type = it.id
                    JOIN Country c ON v.country = c.CountryID
                    JOIN Region r ON c.region = r.RegionID
                    JOIN Antigen a ON v.antigen = a.AntigenID
                    ORDER BY v.year DESC;
                    """;

            ResultSet rs = stmt.executeQuery(sql);
            JSONArray jsonArray = new JSONArray();

            while (rs.next()) {
                JSONObject record = new JSONObject();
                record.put("infection_type", rs.getString("infection_type"));
                record.put("antigen_code", rs.getString("antigen_code"));
                record.put("antigen", rs.getString("antigen_name"));
                record.put("country", rs.getString("country"));
                record.put("region", rs.getString("region"));
                record.put("year", rs.getInt("year"));
                record.put("target_number", rs.getString("target_number"));
                record.put("doses", rs.getString("doses"));
                record.put("coverage", rs.getString("coverage"));
                jsonArray.put(record);
            }
            try (FileWriter file = new FileWriter(outputPath)) {
                file.write(jsonArray.toString(4));
            }
            System.out.println("vaccination.json successfully written with infection, antigen, and region data!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
