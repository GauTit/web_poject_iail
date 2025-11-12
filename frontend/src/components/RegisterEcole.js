import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Auth.css';

/**
 * Composant d'inscription pour les écoles
 */
const RegisterEcole = () => {
  const [formData, setFormData] = useState({
    username: '',
    email: '',
    password: '',
    confirmPassword: '',
    nom: '',
    adresse: '',
    range: 0,
    contact: '',
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const { registerEcole } = useAuth();
  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    // Validation
    if (formData.password !== formData.confirmPassword) {
      setError('Les mots de passe ne correspondent pas');
      return;
    }

    if (formData.password.length < 6) {
      setError('Le mot de passe doit contenir au moins 6 caractères');
      return;
    }

    setLoading(true);

    try {
      // Préparer les données pour l'API
      const contactList = formData.contact
        ? formData.contact.split(',').map(c => c.trim()).filter(c => c)
        : [];

      const dataToSend = {
        username: formData.username,
        email: formData.email,
        password: formData.password,
        nom: formData.nom,
        adresse: formData.adresse,
        range: parseInt(formData.range) || 0,
        contact: contactList,
      };

      await registerEcole(dataToSend);

      // Rediriger vers le dashboard école
      navigate('/ecole/dashboard');
    } catch (err) {
      if (err.response && err.response.data) {
        // Gérer les erreurs de validation du backend
        if (typeof err.response.data === 'object' && !err.response.data.message) {
          const errorMessages = Object.values(err.response.data).join(', ');
          setError(errorMessages);
        } else {
          setError(err.response.data.message || 'Erreur lors de l\'inscription');
        }
      } else {
        setError('Erreur lors de l\'inscription. Veuillez réessayer.');
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card">
        <h2>Inscription École</h2>
        <p className="auth-subtitle">Créez votre compte école</p>

        {error && <div className="error-message">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="username">Username *</label>
            <input
              type="text"
              id="username"
              name="username"
              value={formData.username}
              onChange={handleChange}
              required
              placeholder="Choisissez un username"
              minLength="3"
            />
          </div>

          <div className="form-group">
            <label htmlFor="email">Email *</label>
            <input
              type="email"
              id="email"
              name="email"
              value={formData.email}
              onChange={handleChange}
              required
              placeholder="votre@email.com"
            />
          </div>

          <div className="form-group">
            <label htmlFor="nom">Nom de l'école *</label>
            <input
              type="text"
              id="nom"
              name="nom"
              value={formData.nom}
              onChange={handleChange}
              required
              placeholder="Ex: École Centrale Paris"
            />
          </div>

          <div className="form-group">
            <label htmlFor="adresse">Adresse</label>
            <input
              type="text"
              id="adresse"
              name="adresse"
              value={formData.adresse}
              onChange={handleChange}
              placeholder="Adresse de l'école"
            />
          </div>

          <div className="form-group">
            <label htmlFor="range">Rang (classement)</label>
            <input
              type="number"
              id="range"
              name="range"
              value={formData.range}
              onChange={handleChange}
              min="0"
              placeholder="0"
            />
          </div>

          <div className="form-group">
            <label htmlFor="contact">Contacts (séparés par des virgules)</label>
            <input
              type="text"
              id="contact"
              name="contact"
              value={formData.contact}
              onChange={handleChange}
              placeholder="Ex: contact@ecole.fr, +33123456789"
            />
          </div>

          <div className="form-group">
            <label htmlFor="password">Mot de passe *</label>
            <input
              type="password"
              id="password"
              name="password"
              value={formData.password}
              onChange={handleChange}
              required
              placeholder="Minimum 6 caractères"
              minLength="6"
            />
          </div>

          <div className="form-group">
            <label htmlFor="confirmPassword">Confirmer le mot de passe *</label>
            <input
              type="password"
              id="confirmPassword"
              name="confirmPassword"
              value={formData.confirmPassword}
              onChange={handleChange}
              required
              placeholder="Confirmez votre mot de passe"
            />
          </div>

          <button type="submit" className="btn-primary" disabled={loading}>
            {loading ? 'Inscription...' : 'S\'inscrire'}
          </button>
        </form>

        <div className="auth-links">
          <p>Vous avez déjà un compte ?</p>
          <Link to="/login" className="link">Se connecter</Link>
        </div>
      </div>
    </div>
  );
};

export default RegisterEcole;
