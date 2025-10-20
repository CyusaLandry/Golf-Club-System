package Dao;

import Model.Membership;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembershipDAO {
    private Connection con;

    // Constructor: Establish connection internally
    public MembershipDAO() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");    
    }

    // Add a new membership
    public void addMembership(Membership membership, int durationInMonths, double amount) throws SQLException {
    String query = "INSERT INTO Membership (MemberID, MembershipTypeID, StartDate, EndDate, Amount) VALUES (?, ?, ?, ?, ?)";

    // Retrieve MembershipType information
    String typeQuery = "SELECT Duration FROM MembershipType WHERE MembershipTypeID = ?";
    PreparedStatement typePs = con.prepareStatement(typeQuery);
    typePs.setInt(1, membership.getMembershipTypeID());
    ResultSet typeRs = typePs.executeQuery();

    if (!typeRs.next()) {
        throw new SQLException("Invalid MembershipTypeID: " + membership.getMembershipTypeID());
    }

    int typeDuration = typeRs.getInt("Duration"); // This is the default duration for the membership type

    // Calculate the final duration
    int totalDuration = typeDuration * durationInMonths;

    // Calculate the end date
    Date endDate = calculateEndDate(membership.getStartDate(), totalDuration);

    // Prepare and execute the INSERT statement
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, membership.getMemberID());
    ps.setInt(2, membership.getMembershipTypeID());
    ps.setDate(3, new java.sql.Date(membership.getStartDate().getTime()));
    ps.setDate(4, new java.sql.Date(endDate.getTime()));
    ps.setDouble(5, amount);  // Set the amount passed as parameter

    ps.executeUpdate();
}


    // Retrieve all memberships with type names
    public List<Membership> getAllMemberships() throws SQLException {
        String query = """
                SELECT m.MembershipID, m.MemberID, mt.TypeName AS MembershipTypeName, 
                       m.StartDate, m.EndDate, m.Amount 
                FROM Membership m 
                JOIN MembershipType mt ON m.MembershipTypeID = mt.MembershipTypeID
                """;

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        List<Membership> memberships = new ArrayList<>();
        while (rs.next()) {
            Membership membership = new Membership();
            membership.setMembershipID(rs.getInt("MembershipID"));
            membership.setMemberID(rs.getInt("MemberID"));
            membership.setMembershipTypeName(rs.getString("MembershipTypeName"));
            membership.setStartDate(rs.getDate("StartDate"));
            membership.setEndDate(rs.getDate("EndDate"));
            membership.setAmount(rs.getDouble("Amount"));

            memberships.add(membership);
        }

        return memberships;
    }
    
    public List<Membership> getMembershipsByMemberId(int memberId) throws SQLException {
    String query = """
            SELECT m.MembershipID, m.MemberID, mt.TypeName AS MembershipTypeName, 
                   m.StartDate, m.EndDate, m.Amount 
            FROM Membership m 
            JOIN MembershipType mt ON m.MembershipTypeID = mt.MembershipTypeID
            WHERE m.MemberID = ?
            """;

    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, memberId); // Set the member ID parameter
    ResultSet rs = ps.executeQuery();

    List<Membership> memberships = new ArrayList<>();

    while (rs.next()) {
        Membership membership = new Membership();
        membership.setMembershipID(rs.getInt("MembershipID"));
        membership.setMemberID(rs.getInt("MemberID"));
        membership.setMembershipTypeName(rs.getString("MembershipTypeName"));
        membership.setStartDate(rs.getDate("StartDate"));
        membership.setEndDate(rs.getDate("EndDate"));
        membership.setAmount(rs.getDouble("Amount"));

        memberships.add(membership); // Add the membership to the list
    }

    return memberships; // Return the list of memberships
}



    // Check if a user has an active membership
    public Membership getActiveMembership(int memberId) throws SQLException {
        String query = "SELECT * FROM Membership WHERE MemberID = ? AND EndDate > CURRENT_DATE LIMIT 1";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, memberId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Membership membership = new Membership();
            membership.setMembershipID(rs.getInt("MembershipID"));
            membership.setMemberID(rs.getInt("MemberID"));
            membership.setMembershipTypeID(rs.getInt("MembershipTypeID"));
            membership.setStartDate(rs.getDate("StartDate"));
            membership.setEndDate(rs.getDate("EndDate"));
            membership.setAmount(rs.getDouble("Amount"));
            return membership;
        }
        return null; // No active membership
    }

    // Get all membership types
    public List<String> getAllMembershipTypes() throws SQLException {
        String query = "SELECT TypeName FROM MembershipType";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        List<String> membershipTypes = new ArrayList<>();
        while (rs.next()) {
            membershipTypes.add(rs.getString("TypeName"));
        }

        return membershipTypes;
    }
public double getMembershipAmountByTypeID(int membershipTypeID) throws SQLException {
    String query = "SELECT FeeAmount FROM MembershipType WHERE MembershipTypeID = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1, membershipTypeID);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        return rs.getDouble("FeeAmount");
    }
    return 0; // Return 0 if no matching type found
}
// Retrieve MembershipTypeID by Name
public int getMembershipTypeIDByName(String membershipTypeName) throws SQLException {
    String query = "SELECT MembershipTypeID FROM MembershipType WHERE TypeName = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, membershipTypeName);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        return rs.getInt("MembershipTypeID");
    }
    return 0;  // Return 0 if no matching type found
}

    // Calculate end date
    public java.sql.Date calculateEndDate(java.sql.Date startDate, int durationInMonths) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTime(new java.util.Date(startDate.getTime()));
        calendar.add(java.util.Calendar.MONTH, durationInMonths);
        return new java.sql.Date(calendar.getTimeInMillis());
    }
}
