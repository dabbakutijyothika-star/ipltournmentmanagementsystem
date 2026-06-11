package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MatchDAO {

    Connection con = DBConnection.getConnection();

    public void addMatch(String team1, String team2,
                         String winner, String date,
                         String venue) {

        try {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO match_table(team1,team2,winner,match_date,venue) VALUES(?,?,?,?,?)"
            );

            ps.setString(1, team1);
            ps.setString(2, team2);
            ps.setString(3, winner);
            ps.setString(4, date);
            ps.setString(5, venue);

            ps.executeUpdate();

            if (winner.equals(team1)) {

                PreparedStatement ps2 = con.prepareStatement(
                    "UPDATE team SET points = points + 2 WHERE name=?"
                );

                ps2.setString(1, team1);
                ps2.executeUpdate();

            } else {

                PreparedStatement ps3 = con.prepareStatement(
                    "UPDATE team SET points = points + 2 WHERE name=?"
                );

                ps3.setString(1, team2);
                ps3.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}