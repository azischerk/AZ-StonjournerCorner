import React from 'react';
import { useNavigate } from 'react-router-dom';
import styles from './LeagueCard.module.css';

export default function LeagueCard({ league }) {
  const navigate = useNavigate();

  const handleClick = () => {
    navigate(`/leagueInfo/${league.leagueId}`); // Navigate to League Info page
  };

  return (
    <div
      className={styles.leagueCard}
      onClick={handleClick}
      style={{ cursor: 'pointer' }}
      tabIndex={0}
      role="button"
      onKeyDown={(e) => {
        if (e.key === 'Enter') handleClick(); // accessibility: Enter key
      }}
    >
      <h3 className={styles.leagueName}>{league.leagueName}</h3>
      {league.leagueLogo && (
        <img
          src={league.leagueLogo}
          alt={`${league.leagueName} Logo`}
          className={styles.leagueLogo}
        />
      )}
    </div>
  );
}
