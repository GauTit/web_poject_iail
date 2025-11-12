import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer les posts
 */
const postService = {
  /**
   * Récupère tous les posts (feed)
   */
  getAllPosts: async () => {
    try {
      const response = await axiosInstance.get('/posts');
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère les posts avec pagination
   */
  getPostsPaginated: async (page = 0, size = 10, sortBy = 'date', sortDirection = 'desc') => {
    try {
      const response = await axiosInstance.get('/posts/page', {
        params: { page, size, sortBy, sortDirection }
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère les posts triés par popularité (nombre de likes)
   */
  getPopularPosts: async (page = 0, size = 10) => {
    try {
      const response = await axiosInstance.get('/posts/popular', {
        params: { page, size }
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère un post par ID
   */
  getPostById: async (id) => {
    try {
      const response = await axiosInstance.get(`/posts/${id}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Récupère les posts d'une école spécifique
   */
  getPostsByEcole: async (ecoleId) => {
    try {
      const response = await axiosInstance.get(`/posts/ecole/${ecoleId}`);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Recherche des posts par mot-clé
   */
  searchPosts: async (keyword) => {
    try {
      const response = await axiosInstance.get('/posts/search', {
        params: { keyword }
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Crée un nouveau post (réservé aux écoles)
   */
  createPost: async (postData) => {
    try {
      const response = await axiosInstance.post('/posts', postData);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Met à jour un post
   */
  updatePost: async (id, postData) => {
    try {
      const response = await axiosInstance.put(`/posts/${id}`, postData);
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Supprime un post
   */
  deletePost: async (id) => {
    try {
      await axiosInstance.delete(`/posts/${id}`);
    } catch (error) {
      throw error;
    }
  },
};

export default postService;
