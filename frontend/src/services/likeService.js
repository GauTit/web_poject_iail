import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer les likes
 */
const likeService = {
  /**
   * Liker un post
   */
  likePost: async (postId) => {
    try {
      await axiosInstance.post(`/likes/post/${postId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Unliker un post
   */
  unlikePost: async (postId) => {
    try {
      await axiosInstance.delete(`/likes/post/${postId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Liker un commentaire
   */
  likeCommentaire: async (commentaireId) => {
    try {
      await axiosInstance.post(`/likes/commentaire/${commentaireId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Unliker un commentaire
   */
  unlikeCommentaire: async (commentaireId) => {
    try {
      await axiosInstance.delete(`/likes/commentaire/${commentaireId}`);
    } catch (error) {
      throw error;
    }
  },

  /**
   * Compter les likes d'un post
   */
  countLikesByPost: async (postId) => {
    try {
      const response = await axiosInstance.get(`/likes/post/${postId}/count`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Compter les likes d'un commentaire
   */
  countLikesByCommentaire: async (commentaireId) => {
    try {
      const response = await axiosInstance.get(`/likes/commentaire/${commentaireId}/count`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },
};

export default likeService;
