package com.techelevator.model;

public class League {

    private int leagueId;
    private String leagueName;
    private int leagueOwner;
    private String leagueLogo;

    public League(){}

    public League(int leagueId, String leagueName, int leagueOwner, String leagueLogo) {
        this.leagueId = leagueId;
        this.leagueName = leagueName;
        this.leagueOwner = leagueOwner;
        this.leagueLogo = leagueLogo;
    }

    public int getLeagueId() {
        return leagueId;
    }

    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }

    public String getLeagueName() {
        return leagueName;
    }

    public void setLeagueName(String leagueName) {
        this.leagueName = leagueName;
    }

    public int getLeagueOwner() {
        return leagueOwner;
    }

    public void setLeagueOwner(int leagueOwner) {
        this.leagueOwner = leagueOwner;
    }

    public String getLeagueLogo() {
        return leagueLogo;
    }

    public void setLeagueLogo(String leagueLogo) {
        this.leagueLogo = leagueLogo;
    }
}
