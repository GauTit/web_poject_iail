import React from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Dashboard.css';

/**
 * Page d'accueil
 */
const Home = () => {
  const { user } = useAuth();

  return (
    <div className="dashboard-container">
      <div className="dashboard-content">
        <h1>Bienvenue sur EcoleConnect</h1>
        <p className="subtitle">La plateforme de connexion entre écoles d'ingénieurs et étudiants en prépa</p>

        {!user ? (
          <div className="home-actions">
            <Link to="/feed" className="btn-large btn-primary">
              📰 Voir le Feed Public
            </Link>
            <Link to="/login" className="btn-large btn-secondary">
              Se connecter
            </Link>
            <div className="register-options">
              <p>Pas encore de compte ?</p>
              <Link to="/register/ecole" className="btn-large btn-secondary">
                S'inscrire en tant qu'école
              </Link>
              <Link to="/register/eleve" className="btn-large btn-secondary">
                S'inscrire en tant qu'élève
              </Link>
            </div>
          </div>
        ) : (
          <div className="home-actions">
            <h2>Bonjour, {user.username} !</h2>
            <p>Vous êtes connecté en tant que {user.role}</p>
            {user.role === 'ECOLE' && (
              <Link to="/ecole/dashboard" className="btn-large btn-primary">
                Accéder au Dashboard
              </Link>
            )}
            {user.role === 'ELEVE' && (
              <Link to="/eleve/dashboard" className="btn-large btn-primary">
                Accéder au Dashboard
              </Link>
            )}
            {user.role === 'ADMIN' && (
              <Link to="/admin/dashboard" className="btn-large btn-primary">
                Accéder au Dashboard
              </Link>
            )}
          </div>
        )}
      </div>
    </div>
  );
};

export default Home;
