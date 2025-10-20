/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.GolfCourse;

public class GolfCourseDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public GolfCourseDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Add a new GolfCourse
    public void addGolfCourse(GolfCourse golfCourse) throws SQLException {
        String query = "INSERT INTO GolfCourse (Name, Location, Holes, Description) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, golfCourse.getName());
        ps.setString(2, golfCourse.getLocation());
        ps.setInt(3, golfCourse.getHoles());
        ps.setString(4, golfCourse.getDescription());
        ps.executeUpdate();
    }

    // Retrieve all GolfCourses
    public List<GolfCourse> getAllGolfCourses() throws SQLException {
        List<GolfCourse> golfCourses = new ArrayList<>();
        String query = "SELECT * FROM GolfCourse";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            GolfCourse golfCourse = new GolfCourse();
            golfCourse.setGolfCourseID(rs.getInt("GolfCourseID"));
            golfCourse.setName(rs.getString("Name"));
            golfCourse.setLocation(rs.getString("Location"));
            golfCourse.setHoles(rs.getInt("Holes"));
            golfCourse.setDescription(rs.getString("Description"));
            golfCourses.add(golfCourse);
        }
        return golfCourses;
    }

    // Update a GolfCourse
    public void updateGolfCourse(GolfCourse golfCourse) throws SQLException {
        String query = "UPDATE GolfCourse SET Name=?, Location=?, Holes=?, Description=? WHERE GolfCourseID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, golfCourse.getName());
        ps.setString(2, golfCourse.getLocation());
        ps.setInt(3, golfCourse.getHoles());
        ps.setString(4, golfCourse.getDescription());
        ps.setInt(5, golfCourse.getGolfCourseID());
        ps.executeUpdate();
    }

    // Delete a GolfCourse by ID
    public void deleteGolfCourse(int golfCourseID) throws SQLException {
        String query = "DELETE FROM GolfCourse WHERE GolfCourseID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, golfCourseID);
        ps.executeUpdate();
    }

    // Retrieve a single GolfCourse by ID
    public GolfCourse getGolfCourseByID(int golfCourseID) throws SQLException {
        String query = "SELECT * FROM GolfCourse WHERE GolfCourseID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, golfCourseID);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            GolfCourse golfCourse = new GolfCourse();
            golfCourse.setGolfCourseID(rs.getInt("GolfCourseID"));
            golfCourse.setName(rs.getString("Name"));
            golfCourse.setLocation(rs.getString("Location"));
            golfCourse.setHoles(rs.getInt("Holes"));
            golfCourse.setDescription(rs.getString("Description"));
            return golfCourse;
        }
        return null;
    }
}
