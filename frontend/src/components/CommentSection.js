import { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import commentaireService from '../services/commentaireService';
import likeService from '../services/likeService';
import './CommentSection.css';

/**
 * Composant récursif pour afficher un commentaire avec ses réponses
 */
const CommentItem = ({ comment, onReply, onDelete, onLike, level = 0 }) => {
  const { user } = useAuth();
  const [showReplyForm, setShowReplyForm] = useState(false);
  const [replyText, setReplyText] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('fr-FR', {
      day: 'numeric',
      month: 'short',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  const handleReplySubmit = async (e) => {
    e.preventDefault();
    if (!replyText.trim()) return;

    setIsSubmitting(true);
    try {
      await onReply(comment.id, replyText);
      setReplyText('');
      setShowReplyForm(false);
    } catch (error) {
      console.error('Erreur lors de la réponse:', error);
    } finally {
      setIsSubmitting(false);
    }
  };

  const canDelete = user && (user.id === comment.auteurId || user.role === 'ADMIN');

  return (
    <div className={`comment-item level-${level}`}>
      <div className="comment-header">
        <div className="comment-author">
          <span className="author-avatar">{comment.auteurUsername.charAt(0).toUpperCase()}</span>
          <span className="author-username">{comment.auteurUsername}</span>
          <span className="comment-date">{formatDate(comment.date)}</span>
        </div>
      </div>

      <div className="comment-content">{comment.contenu}</div>

      <div className="comment-actions">
        <button
          className={`like-btn ${comment.likedByCurrentUser ? 'liked' : ''}`}
          onClick={() => onLike(comment.id)}
        >
          {comment.likedByCurrentUser ? '❤️' : '🤍'} {comment.nombreLikes}
        </button>

        {level < 3 && (
          <button
            className="reply-btn"
            onClick={() => setShowReplyForm(!showReplyForm)}
          >
            💬 Répondre
          </button>
        )}

        {canDelete && (
          <button
            className="delete-btn"
            onClick={() => onDelete(comment.id)}
          >
            🗑️ Supprimer
          </button>
        )}
      </div>

      {showReplyForm && (
        <form className="reply-form" onSubmit={handleReplySubmit}>
          <textarea
            value={replyText}
            onChange={(e) => setReplyText(e.target.value)}
            placeholder="Écrivez votre réponse..."
            rows="2"
            required
          />
          <div className="reply-form-actions">
            <button type="submit" disabled={isSubmitting} className="btn-submit">
              {isSubmitting ? 'Envoi...' : 'Envoyer'}
            </button>
            <button
              type="button"
              onClick={() => {
                setShowReplyForm(false);
                setReplyText('');
              }}
              className="btn-cancel"
            >
              Annuler
            </button>
          </div>
        </form>
      )}

      {comment.reponses && comment.reponses.length > 0 && (
        <div className="comment-replies">
          {comment.reponses.map((reply) => (
            <CommentItem
              key={reply.id}
              comment={reply}
              onReply={onReply}
              onDelete={onDelete}
              onLike={onLike}
              level={level + 1}
            />
          ))}
        </div>
      )}
    </div>
  );
};

/**
 * Composant section de commentaires complète
 */
const CommentSection = ({ postId }) => {
  const [comments, setComments] = useState([]);
  const [newComment, setNewComment] = useState('');
  const [loading, setLoading] = useState(true);
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [error, setError] = useState('');

  // Charger les commentaires au montage
  useState(() => {
    loadComments();
  }, [postId]);

  const loadComments = async () => {
    setLoading(true);
    setError('');
    try {
      const data = await commentaireService.getCommentairesByPost(postId);
      setComments(data);
    } catch (err) {
      console.error('Erreur chargement commentaires:', err);
      setError('Impossible de charger les commentaires');
    } finally {
      setLoading(false);
    }
  };

  const handleAddComment = async (e) => {
    e.preventDefault();
    if (!newComment.trim()) return;

    setIsSubmitting(true);
    setError('');

    try {
      await commentaireService.createCommentaire({
        contenu: newComment,
        postId: postId,
      });
      setNewComment('');
      await loadComments();
    } catch (err) {
      console.error('Erreur ajout commentaire:', err);
      setError('Impossible d\'ajouter le commentaire');
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleReply = async (parentCommentaireId, contenu) => {
    try {
      await commentaireService.createCommentaire({
        contenu,
        postId: postId,
        parentCommentaireId,
      });
      await loadComments();
    } catch (err) {
      console.error('Erreur réponse commentaire:', err);
      throw err;
    }
  };

  const handleDelete = async (commentId) => {
    if (!window.confirm('Êtes-vous sûr de vouloir supprimer ce commentaire ?')) {
      return;
    }

    try {
      await commentaireService.deleteCommentaire(commentId);
      await loadComments();
    } catch (err) {
      console.error('Erreur suppression commentaire:', err);
      setError('Impossible de supprimer le commentaire');
    }
  };

  const handleLike = async (commentId) => {
    try {
      const comment = findCommentById(comments, commentId);
      if (!comment) return;

      if (comment.likedByCurrentUser) {
        await likeService.unlikeCommentaire(commentId);
      } else {
        await likeService.likeCommentaire(commentId);
      }
      await loadComments();
    } catch (err) {
      console.error('Erreur like commentaire:', err);
    }
  };

  const findCommentById = (commentsList, id) => {
    for (const comment of commentsList) {
      if (comment.id === id) return comment;
      if (comment.reponses) {
        const found = findCommentById(comment.reponses, id);
        if (found) return found;
      }
    }
    return null;
  };

  if (loading) {
    return <div className="comment-section-loading">Chargement des commentaires...</div>;
  }

  return (
    <div className="comment-section">
      <h3>Commentaires ({comments.length})</h3>

      {error && <div className="comment-error">{error}</div>}

      <form className="comment-form" onSubmit={handleAddComment}>
        <textarea
          value={newComment}
          onChange={(e) => setNewComment(e.target.value)}
          placeholder="Écrivez un commentaire..."
          rows="3"
          required
        />
        <button type="submit" disabled={isSubmitting} className="btn-submit">
          {isSubmitting ? 'Envoi...' : 'Commenter'}
        </button>
      </form>

      <div className="comments-list">
        {comments.length === 0 ? (
          <p className="no-comments">Aucun commentaire pour le moment. Soyez le premier !</p>
        ) : (
          comments.map((comment) => (
            <CommentItem
              key={comment.id}
              comment={comment}
              onReply={handleReply}
              onDelete={handleDelete}
              onLike={handleLike}
            />
          ))
        )}
      </div>
    </div>
  );
};

export default CommentSection;
