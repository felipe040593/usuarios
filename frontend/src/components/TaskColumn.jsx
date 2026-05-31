import TaskCard from './TaskCard';

export default function TaskColumn({ title, icon, tasks, onEdit, onDelete, onCompletar, emptyText }) {
  return (
    <section className="column">
      <header className="column__header">
        <span className="column__icon">{icon}</span>
        <h2>{title}</h2>
        <span className="column__count">{tasks.length}</span>
      </header>
      <div className="column__body">
        {tasks.length === 0 ? (
          <p className="column__empty">{emptyText}</p>
        ) : (
          tasks.map((tarea) => (
            <TaskCard
              key={tarea.id}
              tarea={tarea}
              onEdit={onEdit}
              onDelete={onDelete}
              onCompletar={onCompletar}
            />
          ))
        )}
      </div>
    </section>
  );
}
