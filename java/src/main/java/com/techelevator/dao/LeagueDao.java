package com.techelevator.dao;

import com.techelevator.model.League;
import com.techelevator.model.LeagueDto;

import java.util.List;

public interface LeagueDao {

    League createLeague(LeagueDto league);

    League getLeagueByName(String leagueName);

    List<League> getAllLeagues();

    List<League> getLeaguesByOwnerId(int userId);

    League getLeagueById(int leagueId);

    List<Integer> getPlayersByLeague(int leagueId);

    int addPlayerToLeague(int leagueId, int userId);
}
