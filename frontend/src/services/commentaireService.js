import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer les commentaires
 */
const commentaireService = {
  /**
   * Créer un nouveau commentaire
   */
  createCommentaire: async (commentaireData) => {
    try {
      const response = await axiosInstance.post('/commentaires', commentaireData);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupérer les commentaires d'un post (avec threads)
   */
  getCommentairesByPost: async (postId) => {
    try {
      const response = await axiosInstance.get(`/commentaires/post/${postId}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupérer un commentaire par ID
   */
  getCommentaireById: async (id) => {
    try {
      const response = await axiosInstance.get(`/commentaires/${id}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Mettre à jour un commentaire
   */
  updateCommentaire: async (id, contenu) => {
    try {
      const response = await axiosInstance.put(`/commentaires/${id}`, { contenu });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Supprimer un commentaire
   */
  deleteCommentaire: async (id) => {
    try {
      await axiosInstance.delete(`/commentaires/${id}`);
    } catch (error) {
      throw error;
    }
  },
};

export default commentaireService;
