package dao;

import java.sql.*;

public class PlayerDAO {

    Connection con = DBConnection.getConnection();

    public void addPlayer(String name, String role, int teamId) {

        try {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO player(name, role, team_id) VALUES(?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, role);
            ps.setInt(3, teamId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}