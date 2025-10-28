import { useContext, useState, useEffect } from 'react';
import LeagueCard from '../../components/LeagueCard/LeagueCard';
import { UserContext } from '../../context/UserContext';
import LeagueService from '../../services/LeagueService';

export default function HomeView() {
  const user = useContext(UserContext);

  const [allLeagues, setAllLeagues] = useState([]);

  useEffect(() => {
    loadAllLeagues();
  }, []);

  function loadAllLeagues() {
    LeagueService.getAllLeagues()
      .then(response => {
        setAllLeagues(response.data);
      })
      .catch(error => {
        console.error('Error fetching all leagues:', error);
      });
  }

  return (
    <div>
      <h1>
        Welcome to the Stonjourner Corner!
      </h1>
      <div>
        <h2>List of Leagues</h2>
        {allLeagues.map(league => (
          <LeagueCard key={league.leagueId} league={league} />
        ))}
      </div>
    </div>
  );
}