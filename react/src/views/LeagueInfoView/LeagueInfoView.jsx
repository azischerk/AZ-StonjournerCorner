import { useContext, useEffect, useState } from 'react';
import styles from './LeagueInfoView.module.css';
import LeagueService from '../../services/LeagueService';
import { useParams } from 'react-router-dom';
import { UserContext } from '../../context/UserContext';

export default function LeagueInfoView() {
    const [page, setPage] = useState('players');
    const { leagueId } = useParams();
    const [leagueInfo, setLeagueInfo] = useState(null);
    const user = useContext(UserContext);
    const [players, setPlayers] = useState([]);

    useEffect(() => {
        LeagueService.getLeagueById(leagueId)
            .then((response) => {
                setLeagueInfo(response.data);
            })
            .catch((error) => {
                console.error('Error fetching league info:', error);
            });
    }, [leagueId]);

    useEffect(() => {
        LeagueService.getPlayersByLeague(leagueId)
            .then((response) => {
                setPlayers(response.data);
            })
            .catch((error) => {
                console.error('Error fetching players:', error);
            });
    }, [leagueId]);

    return (
        <div>
            {!leagueInfo ? (
                <div>Loading league info...</div>
            ) : (
                <>
                    <div className={styles.leagueHeader}>
                        <div className={styles.navButtons}>
                            <button onClick={() => setPage('players')}>Players</button>
                            <button onClick={() => setPage('draft')}>Draft Board</button>
                            <button onClick={() => setPage('schedule')}>Schedule</button>
                        </div>
                        <img
                            src={leagueInfo.leagueLogo}
                            alt="League Logo"
                            className={styles.logo}
                        />
                        <div>
                            <h1>{leagueInfo.leagueName}</h1>
                            {user?.id === leagueInfo.leagueOwner && (
                                <p className={styles.ownerTag}>You are the league owner</p>
                            )}
                        </div>
                    </div>

                    {page === 'players' && (
                        user?.id === leagueInfo.leagueOwner ? (
                            <div>👑 Owner Player Management View
                            <button className={styles.addButton}>+ Add Player</button>
                            <ul>
                                {players.map(player => (
                                    <li key={player.id}>{player.name}</li>
                                ))}
                            </ul>
                            </div>
                        ) : (
                            <div>🙋 Guest Player View</div>
                        )
                    )}

                    {page === 'draft' && (
                        user?.id === leagueInfo.leagueOwner ? (
                            <div>🛠️ Owner Draft Management</div>
                        ) : (
                            <div>📋 Guest Draft View</div>
                        )
                    )}

                    {page === 'schedule' && (
                        user?.id === leagueInfo.leagueOwner ? (
                            <div>📅 Owner Schedule Controls</div>
                        ) : (
                            <div>🗓️ Guest Schedule View</div>
                        )
                    )}
                </>
            )}
        </div>
    );
}
