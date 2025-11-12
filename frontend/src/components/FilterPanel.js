import React from 'react';
import './FilterPanel.css';

/**
 * Composant panneau de filtres et tri
 */
const FilterPanel = ({ filters, onFilterChange }) => {
  const handleSortChange = (e) => {
    onFilterChange({ ...filters, sortBy: e.target.value });
  };

  const handleDirectionChange = (e) => {
    onFilterChange({ ...filters, sortDirection: e.target.value });
  };

  const handleViewModeChange = (mode) => {
    onFilterChange({ ...filters, viewMode: mode });
  };

  return (
    <div className="filter-panel">
      <div className="filter-section">
        <label htmlFor="sortBy" className="filter-label">
          Trier par :
        </label>
        <select
          id="sortBy"
          className="filter-select"
          value={filters.sortBy || 'date'}
          onChange={handleSortChange}
        >
          <option value="date">Date de publication</option>
          <option value="titre">Titre</option>
        </select>
      </div>

      <div className="filter-section">
        <label htmlFor="sortDirection" className="filter-label">
          Ordre :
        </label>
        <select
          id="sortDirection"
          className="filter-select"
          value={filters.sortDirection || 'desc'}
          onChange={handleDirectionChange}
        >
          <option value="desc">Plus récent d'abord</option>
          <option value="asc">Plus ancien d'abord</option>
        </select>
      </div>

      <div className="filter-section">
        <label className="filter-label">Mode d'affichage :</label>
        <div className="view-mode-buttons">
          <button
            className={`view-mode-btn ${filters.viewMode === 'all' ? 'active' : ''}`}
            onClick={() => handleViewModeChange('all')}
          >
            Tous les posts
          </button>
          <button
            className={`view-mode-btn ${filters.viewMode === 'popular' ? 'active' : ''}`}
            onClick={() => handleViewModeChange('popular')}
          >
            Les plus populaires
          </button>
        </div>
      </div>
    </div>
  );
};

export default FilterPanel;
