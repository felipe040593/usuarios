import { useEffect, useState } from 'react';

const ESTADOS = [
  { value: 'PENDIENTE', label: 'Pendiente' },
  { value: 'EN_PROGRESO', label: 'En progreso' },
  { value: 'COMPLETADA', label: 'Completada' },
];

const PRIORIDADES = [
  { value: 'BAJA', label: 'Baja' },
  { value: 'MEDIA', label: 'Media' },
  { value: 'ALTA', label: 'Alta' },
];

const emptyForm = {
  titulo: '',
  descripcion: '',
  fechaVencimiento: '',
  prioridad: 'MEDIA',
  estado: 'PENDIENTE',
};

export default function TaskForm({ open, onClose, onSubmit, tareaEdit, loading }) {
  const [form, setForm] = useState(emptyForm);
  const isEdit = !!tareaEdit;

  useEffect(() => {
    if (tareaEdit) {
      setForm({
        titulo: tareaEdit.titulo || '',
        descripcion: tareaEdit.descripcion || '',
        fechaVencimiento: tareaEdit.fechaVencimiento || '',
        prioridad: tareaEdit.prioridad || 'MEDIA',
        estado: tareaEdit.estado || 'PENDIENTE',
      });
    } else {
      setForm(emptyForm);
    }
  }, [tareaEdit, open]);

  if (!open) return null;

  function handleChange(e) {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  function handleSubmit(e) {
    e.preventDefault();
    const payload = {
      titulo: form.titulo,
      descripcion: form.descripcion || null,
      prioridad: form.prioridad,
      estado: form.estado,
    };
    if (form.fechaVencimiento) {
      payload.fechaVencimiento = form.fechaVencimiento;
    }
    onSubmit(payload);
  }

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal" onClick={(e) => e.stopPropagation()}>
        <div className="modal__header">
          <h2>{isEdit ? 'Editar tarea' : 'Nueva tarea'}</h2>
          <button type="button" className="modal__close" onClick={onClose} aria-label="Cerrar">
            ×
          </button>
        </div>
        <form onSubmit={handleSubmit} className="form">
          <label>
            Título *
            <input name="titulo" value={form.titulo} onChange={handleChange} required maxLength={200} />
          </label>
          <label>
            Descripción
            <textarea
              name="descripcion"
              value={form.descripcion}
              onChange={handleChange}
              rows={3}
              maxLength={1000}
            />
          </label>
          <label>
            Fecha de vencimiento
            <input
              type="date"
              name="fechaVencimiento"
              value={form.fechaVencimiento}
              onChange={handleChange}
            />
          </label>
          <div className="form__row">
            <label>
              Prioridad *
              <select name="prioridad" value={form.prioridad} onChange={handleChange} required>
                {PRIORIDADES.map((o) => (
                  <option key={o.value} value={o.value}>
                    {o.label}
                  </option>
                ))}
              </select>
            </label>
            <label>
              Estado
              <select name="estado" value={form.estado} onChange={handleChange}>
                {ESTADOS.map((o) => (
                  <option key={o.value} value={o.value}>
                    {o.label}
                  </option>
                ))}
              </select>
            </label>
          </div>
          <div className="modal__actions">
            <button type="button" className="btn btn--ghost" onClick={onClose}>
              Cancelar
            </button>
            <button type="submit" className="btn btn--primary" disabled={loading}>
              {loading ? 'Guardando...' : isEdit ? 'Guardar cambios' : 'Crear tarea'}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
