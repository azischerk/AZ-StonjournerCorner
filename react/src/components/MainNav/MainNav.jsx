import { Link, NavLink } from 'react-router-dom';
import { useContext } from 'react';
import { UserContext } from '../../context/UserContext';
import styles from './MainNav.module.css';

export default function MainNav() {
  const user = useContext(UserContext);

  return (
    <nav id="main-nav" className={styles.mainNav}>
      <img src="src\img\emote 1.png" alt="PDLM Logo" className={styles.logo} />
      <div className="nav-link">
        <NavLink to="/">Home</NavLink>
      </div>
      {user ? (
        <>
          <div className="nav-link">
            <NavLink to="/myLeagues">
              My Leagues
            </NavLink>
          </div>
          <div className="nav-link">
            <NavLink to="/createLeague">
              Create League
            </NavLink>
          </div>
          <div className="nav-link">
            <Link to="/logout">
              Logout
            </Link>
          </div>
        </>
      ) : (
        <div className="nav-link">
          <NavLink to="/login">
            Login
          </NavLink>
        </div>
      )}
    </nav>
  );
}
