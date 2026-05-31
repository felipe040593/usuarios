package com.usuarios.usuarios.repository;

import com.usuarios.usuarios.entity.Tarea;
import com.usuarios.usuarios.model.EstadoTarea;
import com.usuarios.usuarios.model.PrioridadTarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * Capa de acceso a datos para tareas.
 * Incluye consultas personalizadas para búsqueda y filtrado del ejercicio.
 */
public interface TareaRepository extends JpaRepository<Tarea, Long> {

    /**
     * Obtiene una tarea solo si pertenece al usuario indicado.
     * Impide que un usuario acceda a tareas de otro (seguridad por propietario).
     */
    Optional<Tarea> findByIdAndUsuarioId(Long id, Long usuarioId);

    /**
     * Búsqueda y filtrado combinados.
     * - estado y prioridad: si son null, no se filtran.
     * - busqueda: texto en título o descripción (insensible a mayúsculas).
     * Ejemplo de uso desde el front: GET /api/tareas?busqueda=informe&estado=PENDIENTE
     */
    @Query("""
            SELECT t FROM Tarea t
            WHERE t.usuario.id = :usuarioId
              AND (:estado IS NULL OR t.estado = :estado)
              AND (:prioridad IS NULL OR t.prioridad = :prioridad)
              AND (
                :busqueda IS NULL OR :busqueda = ''
                OR LOWER(t.titulo) LIKE LOWER(CONCAT('%', :busqueda, '%'))
                OR LOWER(t.descripcion) LIKE LOWER(CONCAT('%', :busqueda, '%'))
              )
            ORDER BY t.fechaCreacion DESC
            """)
    List<Tarea> buscarConFiltros(
            @Param("usuarioId") Long usuarioId,
            @Param("estado") EstadoTarea estado,
            @Param("prioridad") PrioridadTarea prioridad,
            @Param("busqueda") String busqueda);
}
