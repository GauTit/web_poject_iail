import React from 'react';
import { useAuth } from '../context/AuthContext';
import { Link } from 'react-router-dom';
import './Dashboard.css';

/**
 * Dashboard pour les écoles
 */
const EcoleDashboard = () => {
  const { user } = useAuth();

  return (
    <div className="dashboard-container">
      <div className="dashboard-content">
        <h1>Dashboard École</h1>
        <p className="subtitle">Bienvenue, {user.username}</p>

        <div className="dashboard-grid">
          <div className="dashboard-card">
            <h3>Mes Posts</h3>
            <p>Gérez vos publications</p>
            <Link to="/ecole/posts" className="btn-card">Voir les posts</Link>
          </div>

          <div className="dashboard-card">
            <h3>Créer un Post</h3>
            <p>Publiez du contenu pour les étudiants</p>
            <Link to="/ecole/create-post" className="btn-card">Créer</Link>
          </div>

          <div className="dashboard-card">
            <h3>Statistiques</h3>
            <p>Consultez vos performances</p>
            <Link to="/ecole/stats" className="btn-card">Voir les stats</Link>
          </div>

          <div className="dashboard-card">
            <h3>Mon Profil</h3>
            <p>Gérez les informations de votre école</p>
            <Link to="/ecole/profile" className="btn-card">Mon profil</Link>
          </div>
        </div>

        <div className="info-section">
          <h2>Fonctionnalités disponibles</h2>
          <ul>
            <li>Créer et gérer des posts avec upload d'images et PDF</li>
            <li>Consulter les statistiques de votre école (abonnés, vues, likes)</li>
            <li>Modifier les informations de votre école</li>
            <li>Interagir avec les commentaires sur vos posts</li>
          </ul>
        </div>
      </div>
    </div>
  );
};

export default EcoleDashboard;
