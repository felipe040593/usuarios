import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Layout({ children, title }) {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  function handleLogout() {
    logout();
    navigate('/login');
  }

  return (
    <div className="layout">
      <header className="header">
        <div className="header__brand">
          <span className="header__logo">✓</span>
          <div>
            <h1>{title || 'Mis Tareas'}</h1>
            {user && <p className="header__user">Hola, {user.nombre}</p>}
          </div>
        </div>
        <nav className="header__nav">
          {user ? (
            <button type="button" className="btn btn--ghost" onClick={handleLogout}>
              Cerrar sesión
            </button>
          ) : (
            <>
              <Link to="/login" className="btn btn--ghost">
                Iniciar sesión
              </Link>
              <Link to="/registro" className="btn btn--primary">
                Registrarse
              </Link>
            </>
          )}
        </nav>
      </header>
      <main className="main">{children}</main>
    </div>
  );
}
