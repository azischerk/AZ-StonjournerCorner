package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.model.League;
import com.techelevator.model.LeagueDto;
import com.techelevator.model.User;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcLeagueDao implements LeagueDao{

    private final JdbcTemplate jdbcTemplate;

    public JdbcLeagueDao(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public League createLeague(LeagueDto league){
        League newLeague = null;

        String sql = "INSERT INTO leagues (league_name, league_logo, league_owner) VALUES (?,?,?) RETURNING league_id;";

        try {
            int newLeagueId = jdbcTemplate.queryForObject(sql, int.class, league.getLeagueName(),league.getLeagueLogo(),league.getLeagueOwner());

            newLeague = getLeagueById(newLeagueId);
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return newLeague;
    }

    @Override
    public League getLeagueByName(String leagueName){
        if (leagueName == null) throw new IllegalArgumentException("League name cannot be null");
        League league = null;
        String sql = "SELECT * FROM leagues WHERE league_name = TRIM(?);";

        try{
            SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql,leagueName);
            if(rowSet.next()){
                league = mapRowToLeague(rowSet);
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return league;
    }

    @Override
    public League getLeagueById(int leagueId){
        League league = null;

        String sql = "SELECT * FROM leagues WHERE league_id = ?;";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, leagueId);
            if (results.next()) {
                league = mapRowToLeague(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return league;
    }

    @Override
    public List<League> getAllLeagues(){
        List<League> leagues = new ArrayList<>();

        String sql = "SELECT * FROM leagues;";

        try{
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while(results.next()){
                leagues.add(mapRowToLeague(results));
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return leagues;
    }

    @Override
    public List<League> getLeaguesByOwnerId(int userId){
        List<League> leagues = new ArrayList<>();

        String sql = "SELECT * FROM leagues where league_owner = ?;";

        try{
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            while(results.next()){
                leagues.add(mapRowToLeague(results));
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return leagues;
    }

    @Override
    public List<Integer> getPlayersByLeague(int leagueId){
        List<Integer> users = new ArrayList<>();

        String sql = "SELECT user_id FROM league_members WHERE league_id = ?;";

        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, leagueId);
            while (results.next()) {
                users.add(results.getRow());
            }
        }catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return users;
    }

    @Override
    public int addPlayerToLeague(int leagueId, int userId) {
        String sql = "INSERT INTO league_members (league_id, user_id, points) VALUES (?,?,?) RETURNING league_member_id;";
        int newLeagueMemberId;
        try {
            newLeagueMemberId = jdbcTemplate.queryForObject(sql, int.class, leagueId, userId, 110);
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }
        return newLeagueMemberId;
    }

    private League mapRowToLeague(SqlRowSet rs) {
        League league = new League();
        league.setLeagueId(rs.getInt("league_id"));
        league.setLeagueName(rs.getString("league_name"));
        league.setLeagueOwner(rs.getInt("league_owner"));
        league.setLeagueLogo(rs.getString("league_logo"));
        return league;
    }
}
