BEGIN TRANSACTION;

DROP TABLE IF EXISTS pokemon CASCADE;
DROP TABLE IF EXISTS leagues CASCADE;
DROP TABLE IF EXISTS league_members CASCADE;
DROP TABLE IF EXISTS users CASCADE;

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username varchar(50) NOT NULL UNIQUE,
    password_hash varchar(200) NOT NULL,
    discord varchar(50) UNIQUE,
    team_name varchar(50),
    team_logo varchar(200),
    role varchar(50) NOT NULL
);

CREATE TABLE leagues (
    league_id SERIAL PRIMARY KEY,
    league_name varchar(50) NOT NULL UNIQUE,
    league_logo varchar(200),
    league_owner integer NOT NULL,
    CONSTRAINT FK_league_owner FOREIGN KEY (league_owner) REFERENCES users(user_id)
);

CREATE TABLE league_members (
	league_member_id SERIAL PRIMARY KEY,
	league_id INT NOT NULL REFERENCES leagues(league_id) ON DELETE CASCADE,
	user_id INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
	points INT NOT NULL,
	UNIQUE(league_id, user_id)
);

CREATE TABLE pokemon (
    pokemon_id SERIAL PRIMARY KEY,
    pokemon_name varchar(35) NOT NULL,
    point_value integer NOT NULL,
    coach_id integer,
    league_id integer,
    CONSTRAINT FK_coach FOREIGN KEY (coach_id) REFERENCES users(user_id),
    CONSTRAINT FK_league FOREIGN KEY (league_id) REFERENCES leagues(league_id)
);

COMMIT TRANSACTION;