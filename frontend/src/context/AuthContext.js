import React, { createContext, useState, useContext, useEffect } from 'react';
import authService from '../services/authService';

// Créer le contexte d'authentification
const AuthContext = createContext(null);

/**
 * Hook personnalisé pour utiliser le contexte d'authentification
 */
export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
};

/**
 * Provider pour gérer l'état d'authentification global
 */
export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  // Charger l'utilisateur depuis localStorage au montage
  useEffect(() => {
    const currentUser = authService.getCurrentUser();
    if (currentUser) {
      setUser(currentUser);
    }
    setLoading(false);
  }, []);

  /**
   * Connexion
   */
  const login = async (usernameOrEmail, password) => {
    try {
      const response = await authService.login(usernameOrEmail, password);
      setUser({
        id: response.id,
        username: response.username,
        email: response.email,
        role: response.role,
      });
      return response;
    } catch (error) {
      throw error;
    }
  };

  /**
   * Inscription école
   */
  const registerEcole = async (formData) => {
    try {
      const response = await authService.registerEcole(formData);
      setUser({
        id: response.id,
        username: response.username,
        email: response.email,
        role: response.role,
      });
      return response;
    } catch (error) {
      throw error;
    }
  };

  /**
   * Inscription élève
   */
  const registerEleve = async (formData) => {
    try {
      const response = await authService.registerEleve(formData);
      setUser({
        id: response.id,
        username: response.username,
        email: response.email,
        role: response.role,
      });
      return response;
    } catch (error) {
      throw error;
    }
  };

  /**
   * Déconnexion
   */
  const logout = () => {
    authService.logout();
    setUser(null);
  };

  /**
   * Vérifie si l'utilisateur est connecté
   */
  const isAuthenticated = () => {
    return !!user;
  };

  /**
   * Vérifie si l'utilisateur a un rôle spécifique
   */
  const hasRole = (role) => {
    return user && user.role === role;
  };

  const value = {
    user,
    login,
    registerEcole,
    registerEleve,
    logout,
    isAuthenticated,
    hasRole,
    loading,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export default AuthContext;
