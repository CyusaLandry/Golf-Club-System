/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.MembershipType;

public class MembershipTypeDAO {
    private Connection con;

    // Constructor: Establishes the database connection
    public MembershipTypeDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/GolfClub", "root", "");
    }

    // Add a new MembershipType
    public void addMembershipType(MembershipType membershipType) throws SQLException {
        String query = "INSERT INTO MembershipType (TypeName, FeeAmount, Duration, Description) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, membershipType.getTypeName());
        ps.setDouble(2, membershipType.getFeeAmount());
        ps.setInt(3, membershipType.getDuration());
        ps.setString(4, membershipType.getDescription());
        ps.executeUpdate();
    }

    // Retrieve all MembershipTypes
    public List<MembershipType> getAllMembershipTypes() throws SQLException {
        List<MembershipType> membershipTypes = new ArrayList<>();
        String query = "SELECT * FROM MembershipType";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            MembershipType membershipType = new MembershipType();
            membershipType.setMembershipTypeID(rs.getInt("MembershipTypeID"));
            membershipType.setTypeName(rs.getString("TypeName"));
            membershipType.setFeeAmount(rs.getDouble("FeeAmount"));
            membershipType.setDuration(rs.getInt("Duration"));
            membershipType.setDescription(rs.getString("Description"));
            membershipTypes.add(membershipType);
        }
        return membershipTypes;
    }

    // Update a MembershipType
    public void updateMembershipType(MembershipType membershipType) throws SQLException {
        String query = "UPDATE MembershipType SET TypeName=?, FeeAmount=?, Duration=?, Description=? WHERE MembershipTypeID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, membershipType.getTypeName());
        ps.setDouble(2, membershipType.getFeeAmount());
        ps.setInt(3, membershipType.getDuration());
        ps.setString(4, membershipType.getDescription());
        ps.setInt(5, membershipType.getMembershipTypeID());
        ps.executeUpdate();
    }

    // Delete a MembershipType by ID
    public void deleteMembershipType(int membershipTypeID) throws SQLException {
        String query = "DELETE FROM MembershipType WHERE MembershipTypeID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, membershipTypeID);
        ps.executeUpdate();
    }

    // Retrieve a single MembershipType by ID
    public MembershipType getMembershipTypeByID(int membershipTypeID) throws SQLException {
        String query = "SELECT * FROM MembershipType WHERE MembershipTypeID=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, membershipTypeID);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            MembershipType membershipType = new MembershipType();
            membershipType.setMembershipTypeID(rs.getInt("MembershipTypeID"));
            membershipType.setTypeName(rs.getString("TypeName"));
            membershipType.setFeeAmount(rs.getDouble("FeeAmount"));
            membershipType.setDuration(rs.getInt("Duration"));
            membershipType.setDescription(rs.getString("Description"));
            return membershipType;
        }
        return null;
    }

    // Retrieve a single MembershipType by TypeName
    public MembershipType getMembershipTypeByName(String typeName) throws SQLException {
        String query = "SELECT * FROM MembershipType WHERE TypeName=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, typeName);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            MembershipType membershipType = new MembershipType();
            membershipType.setMembershipTypeID(rs.getInt("MembershipTypeID"));
            membershipType.setTypeName(rs.getString("TypeName"));
            membershipType.setFeeAmount(rs.getDouble("FeeAmount"));
            membershipType.setDuration(rs.getInt("Duration"));
            membershipType.setDescription(rs.getString("Description"));
            return membershipType;
        }
        return null;
    }
}
