import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Navbar.css';

/**
 * Composant Navbar avec navigation différenciée par rôle
 */
const Navbar = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/" className="navbar-logo">
          EcoleConnect
        </Link>

        <div className="navbar-menu">
          {user ? (
            <>
              {/* Menu pour les Écoles */}
              {user.role === 'ECOLE' && (
                <>
                  <Link to="/ecole/dashboard" className="nav-link">Dashboard</Link>
                  <Link to="/ecole/posts" className="nav-link">Mes Posts</Link>
                  <Link to="/ecole/create-post" className="nav-link">Créer un Post</Link>
                  <Link to="/ecole/profile" className="nav-link">Mon Profil</Link>
                </>
              )}

              {/* Menu pour les Élèves */}
              {user.role === 'ELEVE' && (
                <>
                  <Link to="/eleve/dashboard" className="nav-link">Dashboard</Link>
                  <Link to="/eleve/feed" className="nav-link">Feed</Link>
                  <Link to="/eleve/abonnements" className="nav-link">Mes Abonnements</Link>
                  <Link to="/eleve/recherche" className="nav-link">Rechercher</Link>
                  <Link to="/eleve/profile" className="nav-link">Mon Profil</Link>
                </>
              )}

              {/* Menu pour les Admins */}
              {user.role === 'ADMIN' && (
                <>
                  <Link to="/admin/dashboard" className="nav-link">Dashboard</Link>
                  <Link to="/admin/users" className="nav-link">Utilisateurs</Link>
                  <Link to="/admin/posts" className="nav-link">Posts</Link>
                  <Link to="/admin/moderation" className="nav-link">Modération</Link>
                </>
              )}

              <div className="navbar-user">
                <span className="user-name">{user.username}</span>
                <span className="user-role">({user.role})</span>
                <button onClick={handleLogout} className="btn-logout">
                  Déconnexion
                </button>
              </div>
            </>
          ) : (
            <>
              <Link to="/feed" className="nav-link">📰 Feed Public</Link>
              <Link to="/login" className="nav-link">Connexion</Link>
              <Link to="/register/ecole" className="nav-link">Inscription École</Link>
              <Link to="/register/eleve" className="nav-link">Inscription Élève</Link>
            </>
          )}
        </div>
      </div>
    </nav>
  );
};

export default Navbar;
