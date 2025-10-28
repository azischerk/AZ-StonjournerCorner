package com.techelevator.dao;

import java.util.ArrayList;
import java.util.List;

import com.techelevator.exception.DaoException;
import com.techelevator.model.RegisterUserDto;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.techelevator.model.User;

@Component
public class JdbcUserDao implements UserDao {

    private final JdbcTemplate jdbcTemplate;

    public JdbcUserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public User getUserById(int userId) {
        User user = null;
        String sql = "SELECT * FROM users WHERE user_id = ?";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql, userId);
            if (results.next()) {
                user = mapRowToUser(results);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }

    @Override
    public List<User> getUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT user_id, username, password_hash, role FROM users";
        try {
            SqlRowSet results = jdbcTemplate.queryForRowSet(sql);
            while (results.next()) {
                User user = mapRowToUser(results);
                users.add(user);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return users;
    }

    @Override
    public User getUserByUsername(String username) {
        if (username == null) throw new IllegalArgumentException("Username cannot be null");
        User user = null;
        String sql = "SELECT * FROM users WHERE username = LOWER(TRIM(?));";
        try {
            SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, username);
            if (rowSet.next()) {
                user = mapRowToUser(rowSet);
            }
        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        }
        return user;
    }

    @Override
    public User createUser(RegisterUserDto user) {
        User newUser = null;

        // SQL for inserting user
        String insertUserSql = "INSERT INTO users " +
                "(username, password_hash, role, discord, team_name, team_logo) " +
                "VALUES (LOWER(TRIM(?)), ?, ?, ?, ?, ?) RETURNING user_id";

        // Encode the password
        String passwordHash = new BCryptPasswordEncoder().encode(user.getPassword());

        // Ensure the role has the ROLE_ prefix
        String ssRole = user.getRole() != null
                ? (user.getRole().toUpperCase().startsWith("ROLE_")
                ? user.getRole().toUpperCase()
                : "ROLE_" + user.getRole().toUpperCase())
                : "ROLE_USER";

        // Optional fields: convert nulls to empty strings if necessary
        String discord = user.getDiscord() != null ? user.getDiscord() : "";
        String teamName = user.getTeamName() != null ? user.getTeamName() : "";
        String teamLogo = user.getTeamLogo() != null ? user.getTeamLogo() : "";

        try {
            // Insert the user and get the generated ID
            int newUserId = jdbcTemplate.queryForObject(
                    insertUserSql,
                    int.class,
                    user.getUsername(),
                    passwordHash,
                    ssRole,
                    discord,
                    teamName,
                    teamLogo
            );

            // Retrieve the full User object
            newUser = getUserById(newUserId);

        } catch (CannotGetJdbcConnectionException e) {
            throw new DaoException("Unable to connect to server or database", e);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Data integrity violation", e);
        }

        return newUser;
    }


    private User mapRowToUser(SqlRowSet rs) {
        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password_hash"));
        user.setActivated(true);
        user.setAuthorities(rs.getString("role"));
        user.setDiscord(rs.getString("discord"));
        user.setTeamName(rs.getString("team_name"));
        user.setTeamLogo(rs.getString("team_logo"));
        return user;
    }

}
