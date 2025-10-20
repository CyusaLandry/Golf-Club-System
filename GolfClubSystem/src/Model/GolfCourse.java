/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class GolfCourse {
    private int golfCourseID;
    private String name;
    private String location;
    private int holes;
    private String description;

    // Getters and Setters
    public int getGolfCourseID() {
        return golfCourseID;
    }
    public void setGolfCourseID(int golfCourseID) {
        this.golfCourseID = golfCourseID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public int getHoles() {
        return holes;
    }
    public void setHoles(int holes) {
        this.holes = holes;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
