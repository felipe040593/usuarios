# Gestión de Tareas

## Estructura del proyecto

```
usuarios/
├── backend/     → API Spring Boot (puerto 8080)
└── frontend/    → React + Vite (puerto 5173)
```

## Cómo ejecutar

### 1. MySQL

Crea la base de datos:

```sql
CREATE DATABASE IF NOT EXISTS usuarios;
```

Ajusta usuario y contraseña en `backend/src/main/resources/application.properties` si es necesario.

### 2. Backend

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

### 3. Frontend (otra terminal)

```powershell
cd frontend
npm install
npm start
```

Abre **http://localhost:5173** (también puedes usar `npm run dev`)
