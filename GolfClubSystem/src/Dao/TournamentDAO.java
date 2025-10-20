/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.Tournament;

public class TournamentDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public TournamentDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Add a new Tournament
    public void addTournament(Tournament tournament) throws SQLException {
    // Check that StartDate is before EndDate
    if (tournament.getStartDate().after(tournament.getEndDate())) {
        throw new SQLException("Start date must be before end date.");
    }

    // Check for overlapping tournaments at the same location
    String overlapQuery = """
        SELECT COUNT(*)
        FROM Tournament
        WHERE Location = ? 
          AND ((StartDate <= ? AND EndDate >= ?) OR (StartDate <= ? AND EndDate >= ?))
    """;
    PreparedStatement checkOverlap = con.prepareStatement(overlapQuery);
    checkOverlap.setString(1, tournament.getLocation());
    checkOverlap.setDate(2, tournament.getEndDate());
    checkOverlap.setDate(3, tournament.getStartDate());
    checkOverlap.setDate(4, tournament.getStartDate());
    checkOverlap.setDate(5, tournament.getEndDate());

    ResultSet rsOverlap = checkOverlap.executeQuery();
    if (rsOverlap.next() && rsOverlap.getInt(1) > 0) {
        throw new SQLException("A tournament with overlapping dates already exists at the same location.");
    }

    // Check for the number of active tournaments
    String activeQuery = "SELECT COUNT(*) FROM Tournament WHERE Status = 'Active'";
    Statement checkActive = con.createStatement();
    ResultSet rsActive = checkActive.executeQuery(activeQuery);
    if (rsActive.next() && rsActive.getInt(1) >= 3) {
        throw new SQLException("Cannot add more than 3 active tournaments.");
    }

    // Proceed with insertion
    String query = """
        INSERT INTO Tournament (Name, StartDate, EndDate, Location, Description, Status)
        VALUES (?, ?, ?, ?, ?, ?)
    """;
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, tournament.getName());
    ps.setDate(2, tournament.getStartDate());
    ps.setDate(3, tournament.getEndDate());
    ps.setString(4, tournament.getLocation());
    ps.setString(5, tournament.getDescription());
    ps.setString(6, tournament.getStatus());
    ps.executeUpdate();
}


    // Retrieve all Tournaments
    public List<Tournament> getAllTournaments() throws SQLException {
        List<Tournament> tournaments = new ArrayList<>();
        String query = "SELECT * FROM Tournament";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Tournament tournament = new Tournament();
            tournament.setTournamentID(rs.getInt("TournamentID"));
            tournament.setName(rs.getString("Name"));
            tournament.setStartDate(rs.getDate("StartDate"));
            tournament.setEndDate(rs.getDate("EndDate"));
            tournament.setLocation(rs.getString("Location"));
            tournament.setDescription(rs.getString("Description"));
            tournament.setStatus(rs.getString("Status"));
            tournaments.add(tournament);
        }
        return tournaments;
    }

    // Update a Tournament
    public void updateTournament(Tournament tournament) throws SQLException {
        String query = "UPDATE Tournament SET Name=?, StartDate=?, EndDate=?, Location=?, Description=?, Status=? WHERE TournamentID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, tournament.getName());
        ps.setDate(2, tournament.getStartDate());
        ps.setDate(3, tournament.getEndDate());
        ps.setString(4, tournament.getLocation());
        ps.setString(5, tournament.getDescription());
        ps.setString(6, tournament.getStatus());
        ps.setInt(7, tournament.getTournamentID());
        ps.executeUpdate();
    }

    // Delete a Tournament by ID
    public void deleteTournament(int tournamentID) throws SQLException {
        String query = "DELETE FROM Tournament WHERE TournamentID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, tournamentID);
        ps.executeUpdate();
    }
// Retrieve a single Tournament by Name
public Tournament getTournamentByName(String name) throws SQLException {
    String query = "SELECT * FROM Tournament WHERE Name=?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, name);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        Tournament tournament = new Tournament();
        tournament.setTournamentID(rs.getInt("TournamentID"));
        tournament.setName(rs.getString("Name"));
        tournament.setStartDate(rs.getDate("StartDate"));
        tournament.setEndDate(rs.getDate("EndDate"));
        tournament.setLocation(rs.getString("Location"));
        tournament.setDescription(rs.getString("Description"));
        tournament.setStatus(rs.getString("Status"));
        return tournament;
    }
    return null; // Return null if no tournament is found with the given name
}
public List<Tournament> getScheduledTournaments() throws SQLException {
        List<Tournament> tournaments = new ArrayList<>();
        String query = "SELECT * FROM Tournament WHERE Status = 'Scheduled'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Tournament tournament = new Tournament();
            tournament.setTournamentID(rs.getInt("TournamentID"));
            tournament.setName(rs.getString("Name"));
            tournament.setStartDate(rs.getDate("StartDate"));
            tournament.setEndDate(rs.getDate("EndDate"));
            tournament.setLocation(rs.getString("Location"));
            tournament.setDescription(rs.getString("Description"));
            tournament.setStatus(rs.getString("Status"));
            tournaments.add(tournament);
        }
        return tournaments;
    }
public List<Tournament> getOngoingTournaments() throws SQLException {
        List<Tournament> tournaments = new ArrayList<>();
        String query = "SELECT * FROM Tournament WHERE Status = 'Ongoing'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Tournament tournament = new Tournament();
            tournament.setTournamentID(rs.getInt("TournamentID"));
            tournament.setName(rs.getString("Name"));
            tournament.setStartDate(rs.getDate("StartDate"));
            tournament.setEndDate(rs.getDate("EndDate"));
            tournament.setLocation(rs.getString("Location"));
            tournament.setDescription(rs.getString("Description"));
            tournament.setStatus(rs.getString("Status"));
            tournaments.add(tournament);
        }
        return tournaments;
    }
    // Retrieve a single Tournament by ID
    public Tournament getTournamentByID(int tournamentID) throws SQLException {
        String query = "SELECT * FROM Tournament WHERE TournamentID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, tournamentID);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Tournament tournament = new Tournament();
            tournament.setTournamentID(rs.getInt("TournamentID"));
            tournament.setName(rs.getString("Name"));
            tournament.setStartDate(rs.getDate("StartDate"));
            tournament.setEndDate(rs.getDate("EndDate"));
            tournament.setLocation(rs.getString("Location"));
            tournament.setDescription(rs.getString("Description"));
            tournament.setStatus(rs.getString("Status"));
            return tournament;
        }
        return null;
    }
}
