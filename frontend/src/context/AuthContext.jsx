import { createContext, useCallback, useContext, useMemo, useState } from 'react';
import * as authApi from '../api/auth';
import { setToken } from '../api/client';

const USER_KEY = 'user';

const AuthContext = createContext(null);

function loadUser() {
  try {
    const raw = localStorage.getItem(USER_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

export function AuthProvider({ children }) {
  const [user, setUser] = useState(loadUser);

  const guardarSesion = useCallback((data) => {
    setToken(data.token);
    const usuario = {
      id: data.usuarioId,
      nombre: data.nombre,
      email: data.email,
    };
    localStorage.setItem(USER_KEY, JSON.stringify(usuario));
    setUser(usuario);
  }, []);

  const registrar = useCallback(
    async (datos) => {
      const data = await authApi.registrar(datos);
      guardarSesion(data);
      return data;
    },
    [guardarSesion]
  );

  const login = useCallback(
    async (datos) => {
      const data = await authApi.login(datos);
      guardarSesion(data);
      return data;
    },
    [guardarSesion]
  );

  const logout = useCallback(() => {
    setToken(null);
    localStorage.removeItem(USER_KEY);
    setUser(null);
  }, []);

  const value = useMemo(
    () => ({
      user,
      isAuthenticated: !!user,
      registrar,
      login,
      logout,
    }),
    [user, registrar, login, logout]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth debe usarse dentro de AuthProvider');
  return ctx;
}
