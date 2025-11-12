import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import ecoleService from '../services/ecoleService';
import SearchBar from './SearchBar';
import './RechercheEcoles.css';

const RechercheEcoles = () => {
  const [ecoles, setEcoles] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    loadEcoles();
  }, []);

  const loadEcoles = async () => {
    try {
      const data = await ecoleService.getAllEcoles();
      setEcoles(data);
    } catch (err) {
      setError('Impossible de charger les écoles');
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = async (keyword) => {
    if (!keyword) {
      loadEcoles();
      return;
    }
    try {
      const data = await ecoleService.searchEcoles(keyword);
      setEcoles(data);
    } catch (err) {
      setError('Erreur lors de la recherche');
    }
  };

  const handleSubscribe = async (ecoleId) => {
    try {
      await ecoleService.subscribe(ecoleId);
      setEcoles(ecoles.map(e => e.id === ecoleId ? { ...e, isSubscribed: true } : e));
    } catch (err) {
      setError('Erreur lors de l\'abonnement');
    }
  };

  const handleUnsubscribe = async (ecoleId) => {
    try {
      await ecoleService.unsubscribe(ecoleId);
      setEcoles(ecoles.map(e => e.id === ecoleId ? { ...e, isSubscribed: false } : e));
    } catch (err) {
      setError('Erreur lors du désabonnement');
    }
  };

  if (loading) return <div className="loading-center">Chargement...</div>;

  return (
    <div className="recherche-container">
      <h1>Rechercher des écoles</h1>
      <p className="subtitle">Découvrez les écoles d'ingénieurs et abonnez-vous</p>

      <SearchBar onSearch={handleSearch} placeholder="Rechercher une école..." />

      {error && <div className="error-message">{error}</div>}

      <div className="ecoles-grid">
        {ecoles.map((ecole) => (
          <div key={ecole.id} className="ecole-card">
            <div className="ecole-avatar">{ecole.nom.charAt(0)}</div>
            <h3>{ecole.nom}</h3>
            <p className="ecole-username">@{ecole.username}</p>
            {ecole.adresse && <p className="ecole-adresse">📍 {ecole.adresse}</p>}
            {ecole.range > 0 && <p className="ecole-rank">Rang: {ecole.range}</p>}
            <div className="ecole-stats">
              <span>{ecole.nombreAbonnes} abonnés</span>
              <span>{ecole.nombrePosts} posts</span>
            </div>
            <div className="ecole-actions">
              <Link to={`/ecole/${ecole.id}`} className="btn-view">Voir le profil</Link>
              {ecole.isSubscribed ? (
                <button onClick={() => handleUnsubscribe(ecole.id)} className="btn-unsubscribe">
                  Ne plus suivre
                </button>
              ) : (
                <button onClick={() => handleSubscribe(ecole.id)} className="btn-subscribe">
                  Suivre
                </button>
              )}
            </div>
          </div>
        ))}
      </div>

      {ecoles.length === 0 && (
        <div className="empty-state">
          <p>Aucune école trouvée</p>
        </div>
      )}
    </div>
  );
};

export default RechercheEcoles;
