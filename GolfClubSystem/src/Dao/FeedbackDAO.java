/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Model.Feedback;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user
 */
public class FeedbackDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public FeedbackDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Add Feedback
    public void addFeedback(Feedback feedback) throws SQLException {
        String query = "INSERT INTO Feedback (MemberID, FeedbackText) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, feedback.getMemberID());
        ps.setString(2, feedback.getFeedbackText());
        ps.executeUpdate();
    }

    // Retrieve all Feedback
    public List<Feedback> getAllFeedback() throws SQLException {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM Feedback";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            Feedback feedback = new Feedback();
            feedback.setFeedbackID(rs.getInt("FeedbackID"));
            feedback.setMemberID(rs.getInt("MemberID"));
            feedback.setFeedbackText(rs.getString("FeedbackText"));
            feedback.setFeedbackDate(rs.getTimestamp("FeedbackDate"));
            feedbackList.add(feedback);
        }

        return feedbackList;
    }

    // Retrieve Feedback by MemberID
    public List<Feedback> getFeedbackByMemberID(int memberID) throws SQLException {
        List<Feedback> feedbackList = new ArrayList<>();
        String query = "SELECT * FROM Feedback WHERE MemberID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, memberID);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Feedback feedback = new Feedback();
            feedback.setFeedbackID(rs.getInt("FeedbackID"));
            feedback.setMemberID(rs.getInt("MemberID"));
            feedback.setFeedbackText(rs.getString("FeedbackText"));
            feedback.setFeedbackDate(rs.getTimestamp("FeedbackDate"));
            feedbackList.add(feedback);
        }

        return feedbackList;
    }
    public List<Feedback> getFeedbackByName(String firstName, String lastName) throws SQLException {
    List<Feedback> feedbackList = new ArrayList<>();
    String query = "SELECT f.FeedbackID, f.MemberID, f.FeedbackText, f.FeedbackDate " +
                   "FROM Feedback f " +
                   "JOIN ClubMembers c ON f.MemberID = c.MemberID " +
                   "WHERE c.FirstName = ? " +
                   (lastName.isEmpty() ? "" : "AND c.LastName = ?");

    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, firstName);
    if (!lastName.isEmpty()) {
        ps.setString(2, lastName);
    }

    ResultSet rs = ps.executeQuery();
    while (rs.next()) {
        Feedback feedback = new Feedback();
        feedback.setFeedbackID(rs.getInt("FeedbackID"));
        feedback.setMemberID(rs.getInt("MemberID"));
        feedback.setFeedbackText(rs.getString("FeedbackText"));
        feedback.setFeedbackDate(rs.getTimestamp("FeedbackDate"));
        feedbackList.add(feedback);
    }
    return feedbackList;
}


    public List<String> getAllUsernames() throws SQLException {
    List<String> usernames = new ArrayList<>();
    String query = "SELECT CONCAT(FirstName, ' ', LastName) AS FullName FROM ClubMembers";
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery(query);

    while (rs.next()) {
        usernames.add(rs.getString("FullName"));
    }
    return usernames;
}

    // Delete Feedback by FeedbackID
    public void deleteFeedback(int feedbackID) throws SQLException {
        String query = "DELETE FROM Feedback WHERE FeedbackID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, feedbackID);
        ps.executeUpdate();
    }
}
