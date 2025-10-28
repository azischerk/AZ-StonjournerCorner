package com.techelevator.model;

import jakarta.validation.constraints.NotEmpty;

public class LeagueDto {

    @NotEmpty
    private String leagueName;
    private int leagueOwner;
    private String leagueLogo;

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
