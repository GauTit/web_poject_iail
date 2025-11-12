import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import postService from '../services/postService';
import fileService from '../services/fileService';
import './CreatePost.css';

const CreatePost = () => {
  const [formData, setFormData] = useState({
    titre: '',
    contenu: '',
  });
  const [file, setFile] = useState(null);
  const [filePreview, setFilePreview] = useState(null);
  const [uploading, setUploading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(false);
  const navigate = useNavigate();

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleFileChange = (e) => {
    const selectedFile = e.target.files[0];
    if (selectedFile) {
      // Vérifier la taille (10MB max)
      if (selectedFile.size > 10 * 1024 * 1024) {
        setError('Le fichier est trop volumineux (max 10MB)');
        return;
      }

      // Vérifier le type
      const validTypes = ['image/png', 'image/jpg', 'image/jpeg', 'image/gif', 'application/pdf'];
      if (!validTypes.includes(selectedFile.type)) {
        setError('Type de fichier non supporté. Utilisez PNG, JPG, GIF ou PDF');
        return;
      }

      setFile(selectedFile);
      setError('');

      // Créer une preview pour les images
      if (selectedFile.type.startsWith('image/')) {
        const reader = new FileReader();
        reader.onloadend = () => {
          setFilePreview(reader.result);
        };
        reader.readAsDataURL(selectedFile);
      } else {
        setFilePreview(null);
      }
    }
  };

  const handleRemoveFile = () => {
    setFile(null);
    setFilePreview(null);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setUploading(true);

    try {
      let fichierUrl = null;

      // Upload du fichier si présent
      if (file) {
        const uploadResponse = await fileService.uploadFile(file);
        fichierUrl = uploadResponse.fileName;
      }

      // Créer le post
      await postService.createPost({
        titre: formData.titre,
        contenu: formData.contenu,
        fichierUrl,
      });

      setSuccess(true);
      setTimeout(() => {
        navigate('/ecole/posts');
      }, 2000);
    } catch (err) {
      console.error('Erreur création post:', err);
      if (err.response?.data?.message) {
        setError(err.response.data.message);
      } else if (typeof err.response?.data === 'object') {
        const errors = Object.values(err.response.data).join(', ');
        setError(errors);
      } else {
        setError('Erreur lors de la création du post');
      }
    } finally {
      setUploading(false);
    }
  };

  if (success) {
    return (
      <div className="create-post-container">
        <div className="success-message-large">
          <h2>✅ Post créé avec succès !</h2>
          <p>Redirection vers vos posts...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="create-post-container">
      <div className="create-post-card">
        <h1>Créer un nouveau post</h1>
        <p className="subtitle">Partagez du contenu avec les étudiants en prépa</p>

        {error && <div className="error-message">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label htmlFor="titre">Titre *</label>
            <input
              type="text"
              id="titre"
              name="titre"
              value={formData.titre}
              onChange={handleChange}
              required
              maxLength="200"
              placeholder="Ex: Journée Portes Ouvertes 2024"
            />
          </div>

          <div className="form-group">
            <label htmlFor="contenu">Contenu *</label>
            <textarea
              id="contenu"
              name="contenu"
              value={formData.contenu}
              onChange={handleChange}
              required
              rows="8"
              maxLength="10000"
              placeholder="Décrivez votre post en détail..."
            />
            <small>{formData.contenu.length} / 10000 caractères</small>
          </div>

          <div className="form-group">
            <label htmlFor="file">Fichier joint (optionnel)</label>
            <p className="file-info">Images (PNG, JPG, GIF) ou PDF - Max 10MB</p>
            {!file ? (
              <div className="file-input-wrapper">
                <input
                  type="file"
                  id="file"
                  accept=".png,.jpg,.jpeg,.gif,.pdf"
                  onChange={handleFileChange}
                />
                <label htmlFor="file" className="file-input-label">
                  📎 Choisir un fichier
                </label>
              </div>
            ) : (
              <div className="file-preview">
                {filePreview && (
                  <img src={filePreview} alt="Preview" className="preview-image" />
                )}
                <div className="file-info-display">
                  <span className="file-name">{file.name}</span>
                  <span className="file-size">
                    {(file.size / 1024 / 1024).toFixed(2)} MB
                  </span>
                </div>
                <button
                  type="button"
                  onClick={handleRemoveFile}
                  className="btn-remove-file"
                >
                  ✕ Retirer
                </button>
              </div>
            )}
          </div>

          <div className="form-actions">
            <button
              type="submit"
              disabled={uploading}
              className="btn-primary"
            >
              {uploading ? 'Création en cours...' : 'Créer le post'}
            </button>
            <button
              type="button"
              onClick={() => navigate('/ecole/dashboard')}
              className="btn-secondary"
            >
              Annuler
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default CreatePost;
