/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class Competitor {
    private int competitorID;
    private int tournamentID;
    private int memberID;
    private Double score; 
    private Integer ranking;

    // Getters and Setters
    public int getCompetitorID() {
        return competitorID;
    }
    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }
    public int getTournamentID() {
        return tournamentID;
    }
    public void setTournamentID(int tournamentID) {
        this.tournamentID = tournamentID;
    }
    public int getMemberID() {
        return memberID;
    }
    public void setMemberID(int memberID) {
        this.memberID = memberID;
    }
    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Integer getRanking() {
        return ranking;
    }

    public void setRanking(Integer ranking) {
        this.ranking = ranking;
    }
}
