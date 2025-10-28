import { useContext, useEffect, useState } from 'react';
import { UserContext } from '../../context/UserContext';
import styles from './MyLeaguesView.module.css';
import LeagueService from '../../services/LeagueService';
import LeagueCard from '../../components/LeagueCard/LeagueCard';

export default function MyLeaguesView() {
  const user = useContext(UserContext);

  const [ownedLeagues, setOwnedLeagues] = useState([]);
  const [playedLeagues, setPlayedLeagues] = useState([]);
  const userId = user ? user.id : null;

  useEffect(() => {
    if (user) {
      loadOwnedLeagues();
    }
  }, [user]);

  function loadOwnedLeagues() {
    LeagueService.getLeaguesByOwner(user.id)
      .then(
        response => {
          setOwnedLeagues(response.data);
        }
      )
      .catch((error) => {
        console.error('Error fetching owned leagues:', error);
      });
  }

  return (
    <div className={styles.myLeaguesView}>
      <h1 className={styles.title}>My Leagues</h1>
      <div className={styles.leagues}>
        <div className={styles.ownedLeagues}>
          <h2 className={styles.subtitle}>Owned Leagues:</h2>
            {ownedLeagues.length > 0 ? (
              ownedLeagues.map((league) => (
                <div key={league.leagueId}>
                  <LeagueCard league={league} />
                </div>
              ))
            ) : (
              <p>No owned leagues found.</p>
            )}
        </div>
        <div className={styles.playedLeagues}>
          <h2 className={styles.subtitle}>Played Leagues:</h2>
        </div>
      </div>
    </div>
  );
}