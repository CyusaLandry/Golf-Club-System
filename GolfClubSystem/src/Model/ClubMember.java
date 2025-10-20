/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
public class ClubMember {
    private int memberID;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private java.sql.Date dateOfBirth;
    private java.sql.Date joinDate;
    private String status; // Active or Inactive
    private String password;   // Added password field
    private String role;       // Added role field (Admin/User)

    // Getters and Setters for memberID
    public int getMemberID() {
        return memberID;
    }
    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }

    // Getters and Setters for firstName
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getters and Setters for lastName
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getters and Setters for email
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    // Getters and Setters for phone
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Getters and Setters for address
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    // Getters and Setters for dateOfBirth
    public java.sql.Date getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(java.sql.Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    // Getters and Setters for joinDate
    public java.sql.Date getJoinDate() {
        return joinDate;
    }
    public void setJoinDate(java.sql.Date joinDate) {
        this.joinDate = joinDate;
    }

    // Getters and Setters for status
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    // Getters and Setters for password (newly added)
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // Getters and Setters for role (newly added)
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}
