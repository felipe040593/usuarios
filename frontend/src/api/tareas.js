import { apiFetch } from './client';

/** Construye query string solo con parámetros definidos */
function buildQuery(filtros) {
  const params = new URLSearchParams();
  if (filtros.busqueda?.trim()) params.set('busqueda', filtros.busqueda.trim());
  if (filtros.estado) params.set('estado', filtros.estado);
  if (filtros.prioridad) params.set('prioridad', filtros.prioridad);
  const qs = params.toString();
  return qs ? `?${qs}` : '';
}

export async function listarTareas(filtros = {}) {
  return apiFetch(`/api/tareas${buildQuery(filtros)}`);
}

export async function crearTarea(tarea) {
  return apiFetch('/api/tareas', {
    method: 'POST',
    body: JSON.stringify(tarea),
  });
}

export async function actualizarTarea(id, tarea) {
  return apiFetch(`/api/tareas/${id}`, {
    method: 'PUT',
    body: JSON.stringify(tarea),
  });
}

export async function eliminarTarea(id) {
  return apiFetch(`/api/tareas/${id}`, { method: 'DELETE' });
}

export async function marcarCompletada(id) {
  return apiFetch(`/api/tareas/${id}/completar`, { method: 'PATCH' });
}
