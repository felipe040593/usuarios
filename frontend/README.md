# Frontend - Gestión de Tareas

Aplicación React (Vite) conectada al backend Spring Boot.

## Requisitos

- Node.js 18+
- Backend corriendo en `http://localhost:8080`

## Instalación y ejecución

```bash
cd frontend
npm install
npm run dev
```

Abre **http://localhost:5173** en el navegador.

## Funcionalidades

- Registro e inicio de sesión
- Panel con tareas en 3 columnas: Pendientes, En progreso, Completadas
- Crear, editar y eliminar tareas
- Marcar como completada
- Buscar por título/descripción y filtrar por estado y prioridad

## Proxy

Las peticiones a `/api` se redirigen al backend (ver `vite.config.js`). No hace falta configurar CORS manualmente en desarrollo.
