import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import ProtectedRoute from './components/ProtectedRoute';
import Navbar from './components/Navbar';
import Home from './components/Home';
import Login from './components/Login';
import RegisterEcole from './components/RegisterEcole';
import RegisterEleve from './components/RegisterEleve';
import EcoleDashboard from './components/EcoleDashboard';
import EleveDashboard from './components/EleveDashboard';
import AdminDashboard from './components/AdminDashboard';
import Feed from './components/Feed';
import CreatePost from './components/CreatePost';
import RechercheEcoles from './components/RechercheEcoles';
import './App.css';

function App() {
  return (
    <Router>
      <AuthProvider>
        <div className="App">
          <Navbar />
          <Routes>
            {/* Routes publiques */}
            <Route path="/" element={<Home />} />
            <Route path="/feed" element={<Feed />} />
            <Route path="/login" element={<Login />} />
            <Route path="/register/ecole" element={<RegisterEcole />} />
            <Route path="/register/eleve" element={<RegisterEleve />} />

            {/* Routes protégées pour les Écoles */}
            <Route
              path="/ecole/dashboard"
              element={
                <ProtectedRoute requiredRole="ECOLE">
                  <EcoleDashboard />
                </ProtectedRoute>
              }
            />
            <Route
              path="/ecole/create-post"
              element={
                <ProtectedRoute requiredRole="ECOLE">
                  <CreatePost />
                </ProtectedRoute>
              }
            />
            <Route
              path="/ecole/*"
              element={
                <ProtectedRoute requiredRole="ECOLE">
                  <div style={{ padding: '40px', textAlign: 'center' }}>
                    <h2>Page en construction</h2>
                    <p>Cette fonctionnalité sera disponible prochainement.</p>
                  </div>
                </ProtectedRoute>
              }
            />

            {/* Routes protégées pour les Élèves */}
            <Route
              path="/eleve/dashboard"
              element={
                <ProtectedRoute requiredRole="ELEVE">
                  <EleveDashboard />
                </ProtectedRoute>
              }
            />
            <Route
              path="/eleve/feed"
              element={
                <ProtectedRoute requiredRole="ELEVE">
                  <Feed />
                </ProtectedRoute>
              }
            />
            <Route
              path="/eleve/recherche"
              element={
                <ProtectedRoute requiredRole="ELEVE">
                  <RechercheEcoles />
                </ProtectedRoute>
              }
            />
            <Route
              path="/eleve/*"
              element={
                <ProtectedRoute requiredRole="ELEVE">
                  <div style={{ padding: '40px', textAlign: 'center' }}>
                    <h2>Page en construction</h2>
                    <p>Cette fonctionnalité sera disponible prochainement.</p>
                  </div>
                </ProtectedRoute>
              }
            />

            {/* Routes protégées pour les Admins */}
            <Route
              path="/admin/dashboard"
              element={
                <ProtectedRoute requiredRole="ADMIN">
                  <AdminDashboard />
                </ProtectedRoute>
              }
            />
            <Route
              path="/admin/*"
              element={
                <ProtectedRoute requiredRole="ADMIN">
                  <div style={{ padding: '40px', textAlign: 'center' }}>
                    <h2>Page en construction</h2>
                    <p>Cette fonctionnalité sera disponible prochainement.</p>
                  </div>
                </ProtectedRoute>
              }
            />

            {/* Redirection par défaut */}
            <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </div>
      </AuthProvider>
    </Router>
  );
}

export default App;
