import { apiFetch } from './client';

export async function registrar({ nombre, email, password }) {
  return apiFetch('/api/auth/registro', {
    method: 'POST',
    body: JSON.stringify({ nombre, email, password }),
  });
}

export async function login({ email, password }) {
  return apiFetch('/api/auth/login', {
    method: 'POST',
    body: JSON.stringify({ email, password }),
  });
}
