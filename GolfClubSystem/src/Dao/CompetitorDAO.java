/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.Competitor;

public class CompetitorDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public CompetitorDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Add a new Competitor
    public void addCompetitor(Competitor competitor) throws SQLException {
    String query = "INSERT INTO Competitor (TournamentID, MemberID, Score, Ranking) VALUES (?, ?, ?, ?)";
    PreparedStatement ps = con.prepareStatement(query);

    ps.setInt(1, competitor.getTournamentID());
    ps.setInt(2, competitor.getMemberID());

    // Check if Score is null
    if (competitor.getScore() == null) {
        ps.setNull(3, java.sql.Types.DOUBLE); // Set NULL for Score
    } else {
        ps.setDouble(3, competitor.getScore());
    }

    // Check if Ranking is null
    if (competitor.getRanking() == null) {
        ps.setNull(4, java.sql.Types.INTEGER); // Set NULL for Ranking
    } else {
        ps.setInt(4, competitor.getRanking());
    }

    ps.executeUpdate();
}


    // Retrieve all Competitors
    public List<Competitor> getAllCompetitors() throws SQLException {
        List<Competitor> competitors = new ArrayList<>();
        String query = "SELECT * FROM Competitor";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Competitor competitor = new Competitor();
            competitor.setCompetitorID(rs.getInt("CompetitorID"));
            competitor.setTournamentID(rs.getInt("TournamentID"));
            competitor.setMemberID(rs.getInt("MemberID"));
            competitor.setScore(rs.getDouble("Score"));
            competitor.setRanking(rs.getInt("Ranking"));
            competitors.add(competitor);
        }
        return competitors;
    }

    // Update a Competitor
    public void updateCompetitor(Competitor competitor) throws SQLException {
        String query = "UPDATE Competitor SET TournamentID=?, MemberID=?, Score=?, Ranking=? WHERE CompetitorID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, competitor.getTournamentID());
        ps.setInt(2, competitor.getMemberID());
        ps.setDouble(3, competitor.getScore());
        ps.setInt(4, competitor.getRanking());
        ps.setInt(5, competitor.getCompetitorID());
        ps.executeUpdate();
    }

    // Delete a Competitor by ID
    public void deleteCompetitor(int competitorID) throws SQLException {
        String query = "DELETE FROM Competitor WHERE CompetitorID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, competitorID);
        ps.executeUpdate();
    }

    // Retrieve a single Competitor by ID
    public Competitor getCompetitorByID(int competitorID) throws SQLException {
    String query = "SELECT * FROM Competitor WHERE CompetitorID = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, competitorID);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        Competitor competitor = new Competitor();
        competitor.setCompetitorID(rs.getInt("CompetitorID"));
        competitor.setTournamentID(rs.getInt("TournamentID"));
        competitor.setMemberID(rs.getInt("MemberID"));
        competitor.setScore(rs.getObject("Score") != null ? rs.getDouble("Score") : null); // Handle null
        competitor.setRanking(rs.getObject("Ranking") != null ? rs.getInt("Ranking") : null); // Handle null
        return competitor;
    }
    return null;
}
    // CompetitorDAO
public List<Competitor> getCompetitorsByMember(int memberID) throws SQLException {
    List<Competitor> competitors = new ArrayList<>();
    String query = "SELECT * FROM Competitor WHERE MemberID=?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, memberID);  // Set the MemberID
    ResultSet rs = ps.executeQuery();

    while (rs.next()) {
        Competitor competitor = new Competitor();
        competitor.setCompetitorID(rs.getInt("CompetitorID"));
        competitor.setTournamentID(rs.getInt("TournamentID"));
        competitor.setMemberID(rs.getInt("MemberID"));
        competitor.setScore(rs.getDouble("Score"));
        competitor.setRanking(rs.getInt("Ranking"));
        competitors.add(competitor);
    }
    return competitors;
}

    
    // Retrieve competitors by tournament ID
    public List<Competitor> getCompetitorsByTournament(int tournamentID) throws SQLException {
        List<Competitor> competitors = new ArrayList<>();
        String query = "SELECT * FROM Competitor WHERE TournamentID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, tournamentID);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Competitor competitor = new Competitor();
            competitor.setCompetitorID(rs.getInt("CompetitorID"));
            competitor.setTournamentID(rs.getInt("TournamentID"));
            competitor.setMemberID(rs.getInt("MemberID"));
            competitor.setScore(rs.getDouble("Score"));
            competitor.setRanking(rs.getInt("Ranking"));
            competitors.add(competitor);
        }
        return competitors;
    }
    
    public List<Integer> getAllUniqueMemberIDs() throws SQLException {
    List<Integer> memberIDs = new ArrayList<>();
    String query = "SELECT DISTINCT MemberID FROM Competitor";
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery(query);

    while (rs.next()) {
        memberIDs.add(rs.getInt("MemberID"));
    }

    return memberIDs;
}

  
    public String getMemberName(int memberID) {
        String memberName = "";
        try {
            String query = "SELECT firstName, lastName FROM ClubMembers WHERE memberID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, memberID);  // Set the MemberID in the query
            ResultSet rs = ps.executeQuery();
            
            // Check if the result set has data and concatenate first and last name
            if (rs.next()) {
                memberName = rs.getString("firstName") + " " + rs.getString("lastName");
            }
        } catch (SQLException e) {
            e.printStackTrace();  // Handle SQL exceptions
        }
        return memberName;  // Return the full member name
    }
    
public boolean isCompetitorRegistered(int memberId, int tournamentId) throws SQLException {
    String query = "SELECT COUNT(*) FROM Competitor WHERE MemberID = ? AND TournamentID = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, memberId);
    ps.setInt(2, tournamentId);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        return rs.getInt(1) > 0; // Returns true if count is greater than 0
    }
    return false;
}

}
