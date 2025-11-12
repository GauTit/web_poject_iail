import axiosInstance from '../config/axiosConfig';

/**
 * Service pour gérer l'upload et le téléchargement de fichiers
 */
const fileService = {
  /**
   * Upload un fichier
   */
  uploadFile: async (file) => {
    try {
      const formData = new FormData();
      formData.append('file', file);

      const response = await axiosInstance.post('/files/upload', formData, {
        headers: {
          'Content-Type': 'multipart/form-data',
        },
      });
      return response.data;
    } catch (error) {
      throw error;
    }
  },

  /**
   * Obtient l'URL de téléchargement d'un fichier
   */
  getFileUrl: (fileName) => {
    return `http://localhost:8080/api/files/download/${fileName}`;
  },

  /**
   * Supprime un fichier
   */
  deleteFile: async (fileName) => {
    try {
      await axiosInstance.delete(`/files/${fileName}`);
    } catch (error) {
      throw error;
    }
  },
};

export default fileService;
