package app;

import database.DBConnection;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ExportInfectionJson {
    public static void main(String[] args) {
        String outputPath = "src/main/resources/web/data/infection.json";
        try (Connection conn = DBConnection.connect();
             Statement stmt = conn.createStatement()) {
            String sql = """
                    SELECT 
                    c.name AS country,
                    it.description AS infection_type,
                    id.year AS year,
                    id.cases AS infection_rate,
                    r.region AS region
                    FROM InfectionData id
                    JOIN Infection_Type it ON id.inf_type = it.id
                    JOIN Country c ON id.country = c.CountryID
                    JOIN Region r ON c.region = r.RegionID
                    ORDER BY id.year DESC;
                    """;

            ResultSet rs = stmt.executeQuery(sql);
            JSONArray jsonArray = new JSONArray();
            while (rs.next()) {
                JSONObject record = new JSONObject();
                record.put("country", rs.getString("country"));
                record.put("infection_type", rs.getString("infection_type"));
                record.put("year", rs.getInt("year"));
                record.put("infection_rate", rs.getDouble("infection_rate"));
                record.put("region", rs.getString("region"));
                jsonArray.put(record);
            }
            try (FileWriter file = new FileWriter(outputPath)) {
                file.write(jsonArray.toString(4));
            }

            System.out.println("infection.json successfully written with infection data!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
