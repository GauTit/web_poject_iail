import React, { useState, useEffect } from 'react';
import postService from '../services/postService';
import likeService from '../services/likeService';
import PostCard from './PostCard';
import SearchBar from './SearchBar';
import FilterPanel from './FilterPanel';
import Pagination from './Pagination';
import './Feed.css';

/**
 * Composant Feed principal avec recherche, filtres et pagination
 */
const Feed = () => {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [searchKeyword, setSearchKeyword] = useState('');
  const [filters, setFilters] = useState({
    sortBy: 'date',
    sortDirection: 'desc',
    viewMode: 'all', // 'all' ou 'popular'
  });
  const [pagination, setPagination] = useState({
    currentPage: 0,
    totalPages: 0,
    pageSize: 10,
  });

  // Charger les posts
  useEffect(() => {
    loadPosts();
  }, [filters, pagination.currentPage, searchKeyword]);

  const loadPosts = async () => {
    setLoading(true);
    setError('');

    try {
      let response;

      if (searchKeyword) {
        // Recherche par mot-clé (pas de pagination backend pour la recherche)
        response = await postService.searchPosts(searchKeyword);
        setPosts(response);
        setPagination(prev => ({ ...prev, totalPages: 1 }));
      } else if (filters.viewMode === 'popular') {
        // Posts populaires avec pagination
        response = await postService.getPopularPosts(pagination.currentPage, pagination.pageSize);
        setPosts(response.content);
        setPagination(prev => ({
          ...prev,
          totalPages: response.totalPages,
        }));
      } else {
        // Tous les posts avec pagination et tri
        response = await postService.getPostsPaginated(
          pagination.currentPage,
          pagination.pageSize,
          filters.sortBy,
          filters.sortDirection
        );
        setPosts(response.content);
        setPagination(prev => ({
          ...prev,
          totalPages: response.totalPages,
        }));
      }
    } catch (err) {
      console.error('Erreur lors du chargement des posts:', err);
      setError('Impossible de charger les posts. Veuillez réessayer.');
    } finally {
      setLoading(false);
    }
  };

  const handleSearch = (keyword) => {
    setSearchKeyword(keyword);
    setPagination(prev => ({ ...prev, currentPage: 0 }));
  };

  const handleFilterChange = (newFilters) => {
    setFilters(newFilters);
    setPagination(prev => ({ ...prev, currentPage: 0 }));
  };

  const handlePageChange = (page) => {
    setPagination(prev => ({ ...prev, currentPage: page }));
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleLike = async (postId) => {
    // Vérifier si l'utilisateur est connecté
    const token = localStorage.getItem('token');
    if (!token) {
      setError('Vous devez être connecté pour liker un post. Créez un compte ou connectez-vous !');
      setTimeout(() => setError(''), 3000);
      return;
    }

    try {
      // Trouver le post dans la liste actuelle
      const post = posts.find(p => p.id === postId);
      if (!post) return;

      if (post.likedByCurrentUser) {
        // Unlike
        await likeService.unlikePost(postId);
        // Mettre à jour l'état local
        setPosts(prevPosts =>
          prevPosts.map(p =>
            p.id === postId
              ? { ...p, likedByCurrentUser: false, nombreLikes: p.nombreLikes - 1 }
              : p
          )
        );
      } else {
        // Like
        await likeService.likePost(postId);
        // Mettre à jour l'état local
        setPosts(prevPosts =>
          prevPosts.map(p =>
            p.id === postId
              ? { ...p, likedByCurrentUser: true, nombreLikes: p.nombreLikes + 1 }
              : p
          )
        );
      }
    } catch (err) {
      console.error('Erreur lors du like/unlike:', err);
      setError('Impossible de liker le post. Veuillez réessayer.');
    }
  };

  const handleViewDetails = (postId) => {
    // TODO: Ouvrir modal ou naviguer vers détail (Phase 6)
    console.log('View details:', postId);
  };

  if (loading) {
    return (
      <div className="feed-container">
        <div className="loading-state">
          <div className="spinner"></div>
          <p>Chargement des posts...</p>
        </div>
      </div>
    );
  }

  return (
    <div className="feed-container">
      <div className="feed-header">
        <h1>Feed</h1>
        <p className="feed-subtitle">Découvrez les dernières publications des écoles d'ingénieurs</p>
      </div>

      <SearchBar onSearch={handleSearch} />

      <FilterPanel filters={filters} onFilterChange={handleFilterChange} />

      {error && (
        <div className="error-banner">
          {error}
        </div>
      )}

      {posts.length === 0 ? (
        <div className="empty-state">
          <p className="empty-icon">📭</p>
          <h3>Aucun post trouvé</h3>
          <p>
            {searchKeyword
              ? `Aucun résultat pour "${searchKeyword}"`
              : 'Aucun post n\'est disponible pour le moment.'}
          </p>
        </div>
      ) : (
        <>
          <div className="posts-list">
            {posts.map((post) => (
              <PostCard
                key={post.id}
                post={post}
                onLike={handleLike}
                onViewDetails={handleViewDetails}
              />
            ))}
          </div>

          {pagination.totalPages > 1 && (
            <Pagination
              currentPage={pagination.currentPage}
              totalPages={pagination.totalPages}
              onPageChange={handlePageChange}
            />
          )}
        </>
      )}
    </div>
  );
};

export default Feed;
