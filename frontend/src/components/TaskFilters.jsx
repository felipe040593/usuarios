const ESTADOS = [
  { value: '', label: 'Todos los estados' },
  { value: 'PENDIENTE', label: 'Pendiente' },
  { value: 'EN_PROGRESO', label: 'En progreso' },
  { value: 'COMPLETADA', label: 'Completada' },
];

const PRIORIDADES = [
  { value: '', label: 'Todas las prioridades' },
  { value: 'BAJA', label: 'Baja' },
  { value: 'MEDIA', label: 'Media' },
  { value: 'ALTA', label: 'Alta' },
];

export default function TaskFilters({ filtros, onChange, onBuscar }) {
  return (
    <div className="filters">
      <div className="filters__search">
        <input
          type="search"
          placeholder="Buscar por título o descripción..."
          value={filtros.busqueda}
          onChange={(e) => onChange({ ...filtros, busqueda: e.target.value })}
          onKeyDown={(e) => e.key === 'Enter' && onBuscar()}
        />
        <button type="button" className="btn btn--primary" onClick={onBuscar}>
          Buscar
        </button>
      </div>
      <div className="filters__row">
        <select
          value={filtros.estado}
          onChange={(e) => {
            const next = { ...filtros, estado: e.target.value };
            onChange(next);
            onBuscar(next);
          }}
        >
          {ESTADOS.map((o) => (
            <option key={o.value} value={o.value}>
              {o.label}
            </option>
          ))}
        </select>
        <select
          value={filtros.prioridad}
          onChange={(e) => {
            const next = { ...filtros, prioridad: e.target.value };
            onChange(next);
            onBuscar(next);
          }}
        >
          {PRIORIDADES.map((o) => (
            <option key={o.value} value={o.value}>
              {o.label}
            </option>
          ))}
        </select>
        <button
          type="button"
          className="btn btn--ghost"
          onClick={() => {
            onChange({ busqueda: '', estado: '', prioridad: '' });
            onBuscar({ busqueda: '', estado: '', prioridad: '' });
          }}
        >
          Limpiar filtros
        </button>
      </div>
    </div>
  );
}
