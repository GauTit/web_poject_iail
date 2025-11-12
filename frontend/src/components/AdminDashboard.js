import React from 'react';
import { useAuth } from '../context/AuthContext';
import { Link } from 'react-router-dom';
import './Dashboard.css';

/**
 * Dashboard pour les administrateurs
 */
const AdminDashboard = () => {
  const { user } = useAuth();

  return (
    <div className="dashboard-container">
      <div className="dashboard-content">
        <h1>Dashboard Administrateur</h1>
        <p className="subtitle">Bienvenue, {user.username}</p>

        <div className="dashboard-grid">
          <div className="dashboard-card">
            <h3>Utilisateurs</h3>
            <p>Gérer les comptes utilisateurs</p>
            <Link to="/admin/users" className="btn-card">Gérer</Link>
          </div>

          <div className="dashboard-card">
            <h3>Posts</h3>
            <p>Modérer les publications</p>
            <Link to="/admin/posts" className="btn-card">Modérer</Link>
          </div>

          <div className="dashboard-card">
            <h3>Commentaires</h3>
            <p>Modérer les commentaires</p>
            <Link to="/admin/commentaires" className="btn-card">Modérer</Link>
          </div>

          <div className="dashboard-card">
            <h3>Statistiques</h3>
            <p>Vue d'ensemble de la plateforme</p>
            <Link to="/admin/stats" className="btn-card">Voir les stats</Link>
          </div>
        </div>

        <div className="info-section">
          <h2>Fonctionnalités d'administration</h2>
          <ul>
            <li>Ajouter, désactiver et supprimer des comptes utilisateurs</li>
            <li>Modérer et supprimer des posts inappropriés</li>
            <li>Modérer et supprimer des commentaires</li>
            <li>Consulter les statistiques globales de la plateforme</li>
            <li>Gérer les signalements</li>
          </ul>
        </div>
      </div>
    </div>
  );
};

export default AdminDashboard;
