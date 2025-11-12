import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer les écoles
 */
const ecoleService = {
  /**
   * Récupère toutes les écoles
   */
  getAllEcoles: async () => {
    try {
      const response = await axiosInstance.get('/public/ecoles');
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Recherche des écoles par nom
   */
  searchEcoles: async (keyword) => {
    try {
      const response = await axiosInstance.get('/public/ecoles/search', {
        params: { keyword }
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère une école par ID
   */
  getEcoleById: async (id) => {
    try {
      const response = await axiosInstance.get(`/public/ecoles/${id}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * S'abonner à une école (élève)
   */
  subscribe: async (ecoleId) => {
    try {
      await axiosInstance.post(`/eleve/abonnements/${ecoleId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Se désabonner d'une école (élève)
   */
  unsubscribe: async (ecoleId) => {
    try {
      await axiosInstance.delete(`/eleve/abonnements/${ecoleId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère les abonnements d'un élève
   */
  getMyAbonnements: async () => {
    try {
      const response = await axiosInstance.get('/eleve/abonnements');
      return response.data;
    } catch (error) {
      throw error;
    }
  },
};

export default ecoleService;
