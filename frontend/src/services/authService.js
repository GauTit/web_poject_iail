import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer l'authentification
 */
const authService = {
  /**
   * Connexion (tous types d'utilisateurs)
   */
  login: async (usernameOrEmail, password) => {
    try {
      const response = await axiosInstance.post('/auth/login', {
        usernameOrEmail,
        password,
      });

      // Stocker le token et les infos user dans localStorage
      if (response.data.token) {
        localStorage.setItem('token', response.data.token);
        localStorage.setItem('user', JSON.stringify({
          id: response.data.id,
          username: response.data.username,
          email: response.data.email,
          role: response.data.role,
        }));
      }

      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Inscription école
   */
  registerEcole: async (formData) => {
    try {
      const response = await axiosInstance.post('/auth/register/ecole', formData);

      // Stocker le token et les infos user dans localStorage
      if (response.data.token) {
        localStorage.setItem('token', response.data.token);
        localStorage.setItem('user', JSON.stringify({
          id: response.data.id,
          username: response.data.username,
          email: response.data.email,
          role: response.data.role,
        }));
      }

      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Inscription élève
   */
  registerEleve: async (formData) => {
    try {
      const response = await axiosInstance.post('/auth/register/eleve', formData);

      // Stocker le token et les infos user dans localStorage
      if (response.data.token) {
        localStorage.setItem('token', response.data.token);
        localStorage.setItem('user', JSON.stringify({
          id: response.data.id,
          username: response.data.username,
          email: response.data.email,
          role: response.data.role,
        }));
      }

      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Déconnexion
   */
  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  },

  /**
   * Récupère l'utilisateur actuel depuis localStorage
   */
  getCurrentUser: () => {
    const userStr = localStorage.getItem('user');
    if (userStr) {
      return JSON.parse(userStr);
    }
    return null;
  },

  /**
   * Vérifie si l'utilisateur est connecté
   */
  isAuthenticated: () => {
    const token = localStorage.getItem('token');
    return !!token;
  },

  /**
   * Vérifie si l'utilisateur a un rôle spécifique
   */
  hasRole: (role) => {
    const user = authService.getCurrentUser();
    return user && user.role === role;
  },
};

export default authService;
