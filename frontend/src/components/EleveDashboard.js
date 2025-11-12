import React from 'react';
import { useAuth } from '../context/AuthContext';
import { Link } from 'react-router-dom';
import './Dashboard.css';

/**
 * Dashboard pour les élèves
 */
const EleveDashboard = () => {
  const { user } = useAuth();

  return (
    <div className="dashboard-container">
      <div className="dashboard-content">
        <h1>Dashboard Élève</h1>
        <p className="subtitle">Bienvenue, {user.username}</p>

        <div className="dashboard-grid">
          <div className="dashboard-card">
            <h3>Feed</h3>
            <p>Découvrez les derniers posts des écoles</p>
            <Link to="/eleve/feed" className="btn-card">Voir le feed</Link>
          </div>

          <div className="dashboard-card">
            <h3>Mes Abonnements</h3>
            <p>Écoles que vous suivez</p>
            <Link to="/eleve/abonnements" className="btn-card">Mes abonnements</Link>
          </div>

          <div className="dashboard-card">
            <h3>Rechercher</h3>
            <p>Trouvez des écoles d'ingénieurs</p>
            <Link to="/eleve/recherche" className="btn-card">Rechercher</Link>
          </div>

          <div className="dashboard-card">
            <h3>Ma Liste de Lecture</h3>
            <p>Posts sauvegardés</p>
            <Link to="/eleve/liste-lecture" className="btn-card">Ma liste</Link>
          </div>
        </div>

        <div className="info-section">
          <h2>Fonctionnalités disponibles</h2>
          <ul>
            <li>Consulter les posts des écoles avec filtres et recherche</li>
            <li>S'abonner aux écoles qui vous intéressent</li>
            <li>Liker et commenter les posts</li>
            <li>Sauvegarder des posts dans votre liste de lecture</li>
            <li>Rechercher des écoles par critères (nom, rang, localisation)</li>
          </ul>
        </div>
      </div>
    </div>
  );
};

export default EleveDashboard;
