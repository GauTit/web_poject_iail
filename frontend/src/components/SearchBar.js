import React, { useState } from 'react';
import './SearchBar.css';

/**
 * Composant barre de recherche
 */
const SearchBar = ({ onSearch, placeholder = "Rechercher des posts..." }) => {
  const [searchTerm, setSearchTerm] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    if (searchTerm.trim()) {
      onSearch(searchTerm.trim());
    }
  };

  const handleClear = () => {
    setSearchTerm('');
    onSearch('');
  };

  return (
    <form className="search-bar" onSubmit={handleSubmit}>
      <div className="search-input-container">
        <span className="search-icon">🔍</span>
        <input
          type="text"
          className="search-input"
          placeholder={placeholder}
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
        />
        {searchTerm && (
          <button
            type="button"
            className="clear-button"
            onClick={handleClear}
          >
            ✕
          </button>
        )}
      </div>
      <button type="submit" className="search-button">
        Rechercher
      </button>
    </form>
  );
};

export default SearchBar;
