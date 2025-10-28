package com.techelevator.controller;


import com.techelevator.dao.LeagueDao;
import com.techelevator.exception.DaoException;
import com.techelevator.model.League;
import com.techelevator.model.LeagueDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@PreAuthorize("isAuthenticated()")
@RequestMapping(path = "/leagues")
public class LeagueController {

    private LeagueDao leagueDao;

    public LeagueController(LeagueDao leagueDao){
        this.leagueDao=leagueDao;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @RequestMapping(path = "/create", method = RequestMethod.POST)
    public void createLeague(@Valid @RequestBody LeagueDto newLeague) {
        try {
            if (leagueDao.getLeagueByName(newLeague.getLeagueName()) != null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "League already exists.");
            } else {
                leagueDao.createLeague(newLeague);
            }
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "League registration failed.");
        }
    }

    @RequestMapping(path = "/allLeagues", method = RequestMethod.GET)
    public List<League> getAllLeagues(){
        List<League> leagues = new ArrayList<>();

        try{
            leagues = leagueDao.getAllLeagues();
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
        return leagues;
    }

    @RequestMapping(path = "/{leagueId}", method = RequestMethod.GET)
    public League getLeagueById(@PathVariable int leagueId){
        League league = null;

        try{
            league = leagueDao.getLeagueById(leagueId);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
        return league;
    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/owner/{userId}", method = RequestMethod.GET)
    public List<League> getLeaguesByOwnerId(@PathVariable int userId){
        List<League> leagues = new ArrayList<>();

        try{
            leagues = leagueDao.getLeaguesByOwnerId(userId);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
        return leagues;
    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/leagues/players/{leagueId}", method = RequestMethod.GET)
    public List<Integer> getPlayersByLeague(@PathVariable int leagueId){
        List<Integer> users = new ArrayList<>();

        try{
            users = leagueDao.getPlayersByLeague(leagueId);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
        return users;
    }

    @PreAuthorize("isAuthenticated()")
    @RequestMapping(path = "/leagues/{leagueId}/addPlayer/{userId}", method = RequestMethod.POST)
    public void addPlayerToLeague(@PathVariable int leagueId, @PathVariable int userId){

        try{
            leagueDao.addPlayerToLeague(leagueId, userId);
        }catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "League registration failed.");
        }
    }
}
