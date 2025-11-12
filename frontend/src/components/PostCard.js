import React from 'react';
import { Link } from 'react-router-dom';
import './PostCard.css';

/**
 * Composant carte pour afficher un post
 */
const PostCard = ({ post, onLike, onViewDetails }) => {
  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('fr-FR', {
      day: 'numeric',
      month: 'long',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  const truncateText = (text, maxLength = 200) => {
    if (text.length <= maxLength) return text;
    return text.substring(0, maxLength) + '...';
  };

  return (
    <div className="post-card">
      <div className="post-header">
        <div className="post-author">
          <div className="author-avatar">
            {post.proprietaireNom ? post.proprietaireNom.charAt(0).toUpperCase() : 'E'}
          </div>
          <div className="author-info">
            <h3 className="author-name">{post.proprietaireNom || 'École'}</h3>
            <p className="author-username">@{post.proprietaireUsername}</p>
          </div>
        </div>
        <span className="post-date">{formatDate(post.date)}</span>
      </div>

      <div className="post-content">
        <h2 className="post-title">{post.titre}</h2>
        <p className="post-text">{truncateText(post.contenu)}</p>

        {post.fichierUrl && (
          <div className="post-attachment">
            <span className="attachment-icon">📎</span>
            <span>Fichier joint</span>
          </div>
        )}
      </div>

      <div className="post-stats">
        <div className="stat-item">
          <button
            className={`like-button ${post.likedByCurrentUser ? 'liked' : ''}`}
            onClick={() => onLike && onLike(post.id)}
          >
            {post.likedByCurrentUser ? '❤️' : '🤍'}
          </button>
          <span>{post.nombreLikes} {post.nombreLikes > 1 ? 'likes' : 'like'}</span>
        </div>
        <div className="stat-item">
          <span className="icon">💬</span>
          <span>{post.nombreCommentaires} {post.nombreCommentaires > 1 ? 'commentaires' : 'commentaire'}</span>
        </div>
      </div>

      <div className="post-actions">
        <button
          className="btn-view-details"
          onClick={() => onViewDetails && onViewDetails(post.id)}
        >
          Voir les détails
        </button>
        <Link to={`/posts/${post.id}`} className="btn-link">
          Voir le post complet →
        </Link>
      </div>
    </div>
  );
};

export default PostCard;
