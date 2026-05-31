const PRIORIDAD_LABEL = { BAJA: 'Baja', MEDIA: 'Media', ALTA: 'Alta' };

function formatFecha(fecha) {
  if (!fecha) return null;
  return new Date(fecha + 'T00:00:00').toLocaleDateString('es-CO', {
    day: 'numeric',
    month: 'short',
    year: 'numeric',
  });
}

export default function TaskCard({ tarea, onEdit, onDelete, onCompletar }) {
  const vencimiento = formatFecha(tarea.fechaVencimiento);
  const esCompletada = tarea.estado === 'COMPLETADA';

  return (
    <article className={`task-card task-card--${tarea.prioridad.toLowerCase()}`}>
      <div className="task-card__header">
        <span className={`badge badge--prioridad badge--${tarea.prioridad.toLowerCase()}`}>
          {PRIORIDAD_LABEL[tarea.prioridad]}
        </span>
        {vencimiento && (
          <span className="task-card__date" title="Fecha de vencimiento">
            📅 {vencimiento}
          </span>
        )}
      </div>
      <h3 className={esCompletada ? 'task-card__title task-card__title--done' : 'task-card__title'}>
        {tarea.titulo}
      </h3>
      {tarea.descripcion && <p className="task-card__desc">{tarea.descripcion}</p>}
      <div className="task-card__actions">
        {!esCompletada && (
          <button type="button" className="btn btn--sm btn--success" onClick={() => onCompletar(tarea)}>
            Completar
          </button>
        )}
        <button type="button" className="btn btn--sm btn--ghost" onClick={() => onEdit(tarea)}>
          Editar
        </button>
        <button type="button" className="btn btn--sm btn--danger" onClick={() => onDelete(tarea)}>
          Eliminar
        </button>
      </div>
    </article>
  );
}
