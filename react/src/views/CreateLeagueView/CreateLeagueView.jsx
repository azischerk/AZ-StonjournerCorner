import { useContext, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import Notification from '../../components/Notification/Notification';
import { UserContext } from '../../context/UserContext';
import LeagueService from '../../services/LeagueService';
import styles from './CreateLeagueView.module.css';
import CloudinaryComp from '../../CloudinaryComp';

export default function CreateLeagueView() {
    const navigate = useNavigate();
    const user = useContext(UserContext);
    const leagueOwner = user.id;

    const [notification, setNotification] = useState(null);

    const [leagueName, setLeagueName] = useState('');
    const [leagueLogo, setLeagueLogo] = useState('');

const handleImageUpload = (result) => {
    console.log('League Logo URL received in parent:', result.info.url);
    setLeagueLogo(result.info.url);
  };
    
    function handleSubmit(event) {
        event.preventDefault();

        LeagueService.createLeague({
            leagueName,
            leagueLogo,
            leagueOwner,
        })
            .then(() => {
                setNotification({ type: 'success', message: 'League created successfully' });
                navigate('/');
            })
            .catch((error) => {
                const message = error.response?.data?.message || 'League creation failed.';
                setNotification({ type: 'error', message: message });
            });
    }

    return (
        <div className={styles.createLeagueView}>
            <h1>Create League</h1>

            <Notification notification={notification} clearNotification={() => setNotification(null)} />

            <form onSubmit={handleSubmit}>
                <div className={styles.textbox}>
                    <label htmlFor="leagueName">League Name:</label>
                    <input
                        type="text"
                        id="leagueName"
                        name="leagueName"
                        value={leagueName}
                        size="50"
                        required
                        autoFocus
                        autoComplete="leagueName"
                        onChange={(event) => setLeagueName(event.target.value)}
                    />
                </div>

                <div className="form-control">
                    <label htmlFor="leagueLogo">League Logo:</label>
                    <CloudinaryComp onUpload={(result) => handleImageUpload(result)} />
                </div>
                {leagueLogo && (
                    <div>
                        <p>Preview:</p>
                        <img src={leagueLogo} alt="League Logo Preview" />
                    </div>
                )}
                <button type="submit" className={`btn-primary ${styles.formButton}`}>
                    Create League
                </button>
            </form>
        </div>
    );
}