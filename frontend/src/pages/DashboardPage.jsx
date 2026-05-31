import { useCallback, useEffect, useState } from 'react';
import Layout from '../components/Layout';
import TaskColumn from '../components/TaskColumn';
import TaskFilters from '../components/TaskFilters';
import TaskForm from '../components/TaskForm';
import * as tareasApi from '../api/tareas';

export default function DashboardPage() {
  const [grupos, setGrupos] = useState({ pendientes: [], enProgreso: [], completadas: [], total: 0 });
  const [filtros, setFiltros] = useState({ busqueda: '', estado: '', prioridad: '' });
  const [filtrosActivos, setFiltrosActivos] = useState(filtros);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [modalOpen, setModalOpen] = useState(false);
  const [tareaEdit, setTareaEdit] = useState(null);
  const [saving, setSaving] = useState(false);

  const cargarTareas = useCallback(async (f = filtrosActivos) => {
    setLoading(true);
    setError('');
    try {
      const data = await tareasApi.listarTareas(f);
      setGrupos(data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }, [filtrosActivos]);

  useEffect(() => {
    cargarTareas();
  }, [cargarTareas]);

  function handleBuscar(override) {
    const f = override ?? filtros;
    setFiltrosActivos(f);
    if (override) setFiltros(override);
  }

  function abrirCrear() {
    setTareaEdit(null);
    setModalOpen(true);
  }

  function abrirEditar(tarea) {
    setTareaEdit(tarea);
    setModalOpen(true);
  }

  async function handleGuardar(payload) {
    setSaving(true);
    try {
      if (tareaEdit) {
        await tareasApi.actualizarTarea(tareaEdit.id, payload);
      } else {
        await tareasApi.crearTarea(payload);
      }
      setModalOpen(false);
      setTareaEdit(null);
      await cargarTareas();
    } catch (err) {
      alert(err.message);
    } finally {
      setSaving(false);
    }
  }

  async function handleEliminar(tarea) {
    if (!window.confirm(`¿Eliminar la tarea "${tarea.titulo}"?`)) return;
    try {
      await tareasApi.eliminarTarea(tarea.id);
      await cargarTareas();
    } catch (err) {
      alert(err.message);
    }
  }

  async function handleCompletar(tarea) {
    try {
      await tareasApi.marcarCompletada(tarea.id);
      await cargarTareas();
    } catch (err) {
      alert(err.message);
    }
  }

  return (
    <Layout>
      <div className="dashboard">
        <div className="dashboard__toolbar">
          <div>
            <h2 className="dashboard__title">Panel de tareas</h2>
            <p className="dashboard__subtitle">{grupos.total} tarea(s) en total</p>
          </div>
          <button type="button" className="btn btn--primary" onClick={abrirCrear}>
            + Nueva tarea
          </button>
        </div>

        <TaskFilters filtros={filtros} onChange={setFiltros} onBuscar={handleBuscar} />

        {error && <div className="alert alert--error">{error}</div>}
        {loading && <p className="loading">Cargando tareas...</p>}

        {!loading && (
          <div className="board">
            <TaskColumn
              title="Pendientes"
              icon="○"
              tasks={grupos.pendientes || []}
              onEdit={abrirEditar}
              onDelete={handleEliminar}
              onCompletar={handleCompletar}
              emptyText="No hay tareas pendientes"
            />
            <TaskColumn
              title="En progreso"
              icon="◐"
              tasks={grupos.enProgreso || []}
              onEdit={abrirEditar}
              onDelete={handleEliminar}
              onCompletar={handleCompletar}
              emptyText="No hay tareas en progreso"
            />
            <TaskColumn
              title="Completadas"
              icon="●"
              tasks={grupos.completadas || []}
              onEdit={abrirEditar}
              onDelete={handleEliminar}
              onCompletar={handleCompletar}
              emptyText="No hay tareas completadas"
            />
          </div>
        )}
      </div>

      <TaskForm
        open={modalOpen}
        onClose={() => {
          setModalOpen(false);
          setTareaEdit(null);
        }}
        onSubmit={handleGuardar}
        tareaEdit={tareaEdit}
        loading={saving}
      />
    </Layout>
  );
}
