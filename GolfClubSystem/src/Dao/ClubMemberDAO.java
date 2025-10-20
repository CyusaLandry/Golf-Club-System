/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.ClubMember;

public class ClubMemberDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public ClubMemberDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Insert a new ClubMember
    public void addClubMember(ClubMember member) throws SQLException { 
    String query;
    PreparedStatement ps;

    if (member.getRole() == null) { // If role is not set, omit it
        query = "INSERT INTO ClubMembers (FirstName, LastName, Email, Phone, Address, DateOfBirth, JoinDate, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        ps = con.prepareStatement(query);
        ps.setString(1, member.getFirstName());
        ps.setString(2, member.getLastName());
        ps.setString(3, member.getEmail());
        ps.setString(4, member.getPhone());
        ps.setString(5, member.getAddress());
        ps.setDate(6, member.getDateOfBirth());
        ps.setDate(7, member.getJoinDate());
        ps.setString(8, member.getPassword());
    } else { // If role is set, include it
        query = "INSERT INTO ClubMembers (FirstName, LastName, Email, Phone, Address, DateOfBirth, JoinDate, Password, Role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        ps = con.prepareStatement(query);
        ps.setString(1, member.getFirstName());
        ps.setString(2, member.getLastName());
        ps.setString(3, member.getEmail());
        ps.setString(4, member.getPhone());
        ps.setString(5, member.getAddress());
        ps.setDate(6, member.getDateOfBirth());
        ps.setDate(7, member.getJoinDate());
        ps.setString(8, member.getPassword());
        ps.setString(9, member.getRole());
    }

    ps.executeUpdate();
}


    // Retrieve all ClubMembers
    public List<ClubMember> getAllClubMembers() throws SQLException {
        List<ClubMember> members = new ArrayList<>();
        String query = "SELECT * FROM ClubMembers";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            ClubMember member = new ClubMember();
            member.setMemberID(rs.getInt("MemberID"));
            member.setFirstName(rs.getString("FirstName"));
            member.setLastName(rs.getString("LastName"));
            member.setEmail(rs.getString("Email"));  // Used email
            member.setPhone(rs.getString("Phone"));
            member.setAddress(rs.getString("Address"));
            member.setDateOfBirth(rs.getDate("DateOfBirth"));
            member.setJoinDate(rs.getDate("JoinDate"));
            member.setStatus(rs.getString("Status"));
            member.setPassword(rs.getString("Password"));  // Added password
            member.setRole(rs.getString("Role"));  // Added role
            members.add(member);
        }
        return members;
    }

    // Update a ClubMember
    public void updateClubMember(ClubMember member) throws SQLException {
        String query = "UPDATE ClubMembers SET FirstName=?, LastName=?, Email=?, Phone=?, Address=?, DateOfBirth=?, Password=? WHERE MemberID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, member.getFirstName());
        ps.setString(2, member.getLastName());
        ps.setString(3, member.getEmail());  // Used email
        ps.setString(4, member.getPhone());
        ps.setString(5, member.getAddress());
        ps.setDate(6, member.getDateOfBirth());
        ps.setString(7, member.getPassword());  // Added password  
        ps.setInt(8, member.getMemberID());
        ps.executeUpdate();
    }

    // Delete a ClubMember by ID
    public void deleteClubMember(int memberID) throws SQLException {
        String query = "DELETE FROM ClubMembers WHERE MemberID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, memberID);
        ps.executeUpdate();
    }

    // Retrieve a single ClubMember by ID
    public ClubMember getClubMemberByID(int memberID) throws SQLException {
        String query = "SELECT * FROM ClubMembers WHERE MemberID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, memberID);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            ClubMember member = new ClubMember();
            member.setMemberID(rs.getInt("MemberID"));
            member.setFirstName(rs.getString("FirstName"));
            member.setLastName(rs.getString("LastName"));
            member.setEmail(rs.getString("Email"));  // Used email
            member.setPhone(rs.getString("Phone"));
            member.setAddress(rs.getString("Address"));
            member.setDateOfBirth(rs.getDate("DateOfBirth"));
            member.setJoinDate(rs.getDate("JoinDate"));
            member.setStatus(rs.getString("Status"));
            member.setPassword(rs.getString("Password"));  // Added password
            member.setRole(rs.getString("Role"));  // Added role
            return member;
        }
        return null;
    }

    // Login functionality: Authenticates by email and password, and returns the role
    public ClubMember login(String email, String password) throws SQLException {
    // Check if the account exists and retrieve its status
    String statusCheckQuery = "SELECT Status FROM ClubMembers WHERE Email = ? AND Password = ?";
    PreparedStatement statusCheckStmt = con.prepareStatement(statusCheckQuery);
    statusCheckStmt.setString(1, email);
    statusCheckStmt.setString(2, password);
    ResultSet statusCheckRs = statusCheckStmt.executeQuery();

    if (statusCheckRs.next()) {
        String status = statusCheckRs.getString("Status");
        
        // Check if the account is not active
        if (!"Active".equalsIgnoreCase(status)) {
            throw new SQLException("Account has been deactivated.");
        }
    } else {
        // If no matching account is found
        return null;
    }

    // Proceed to fetch account details if status is Active
    String query = "SELECT * FROM ClubMembers WHERE Email = ? AND Password = ? AND Status = 'Active'";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, email);
    ps.setString(2, password);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        ClubMember member = new ClubMember();
        member.setMemberID(rs.getInt("MemberID"));
        member.setFirstName(rs.getString("FirstName"));
        member.setLastName(rs.getString("LastName"));
        member.setEmail(rs.getString("Email"));  // Used email
        member.setPhone(rs.getString("Phone"));
        member.setAddress(rs.getString("Address"));
        member.setDateOfBirth(rs.getDate("DateOfBirth"));
        member.setJoinDate(rs.getDate("JoinDate"));
        member.setStatus(rs.getString("Status"));
        member.setPassword(rs.getString("Password"));  // Added password
        member.setRole(rs.getString("Role"));  // Added role
        return member;  // If user exists, return the ClubMember object
    }
    return null;  // If no matching record is found, return null
}
    public boolean isAccountDeactivated(String email) throws SQLException {
    String query = "SELECT Status FROM ClubMembers WHERE Email = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, email);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        String status = rs.getString("Status");
        return "Inactive".equalsIgnoreCase(status); // Return true if the status is 'Inactive'
    }
    return false;
}
public void updateClubMemberStatus(int memberId, String status) throws SQLException {
    String query = "UPDATE ClubMembers SET Status=? WHERE MemberID=?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, status);
    ps.setInt(2, memberId);
    ps.executeUpdate();
}


}
