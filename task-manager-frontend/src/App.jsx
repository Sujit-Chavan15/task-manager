
import { useState, useEffect } from 'react'
import './App.css'
import { getAllTasks, createTask, updateTask, deleteTask } from './services/taskService'

function App() {
  const [tasks, setTasks] = useState([])

  const [showForm, setShowForm] = useState(false)
  const [title, setTitle] = useState('')
  const [description, setDescription] = useState('')
  const [editTaskId, setEditTaskId] = useState(null)

  // Fetch tasks when the component first loads
  useEffect(() => {
    getAllTasks()
      .then((response) => {
        setTasks(response.data)
      })
      .catch((error) => {
        console.error('Error fetching tasks:', error)
      })
  }, [])

  async function handleSubmit(event) {
    event.preventDefault()

    const taskData = {
      title: title,
      description: description,
      completed: editTaskId !== null
        ? tasks.find((task) => task.id === editTaskId).completed
        : false
    }

    try {
      if (editTaskId !== null) {
        // Update existing task
        const response = await updateTask(editTaskId, taskData)

        setTasks(tasks.map((task) =>
          task.id === editTaskId ? response.data : task
        ))

        alert('Task updated successfully!')
      } else {
        // Create new task
        const response = await createTask(taskData)

        setTasks([...tasks, response.data])

        alert('Task created successfully!')
      }

      setTitle('')
      setDescription('')
      setEditTaskId(null)
      setShowForm(false)

    } catch (error) {
      console.error('Error saving task:', error)
      alert('Failed to save task. Please try again.')
    }
  }

  function handleEdit(task) {
    setEditTaskId(task.id)
    setTitle(task.title)
    setDescription(task.description)
    setShowForm(true)
  }

  async function handleComplete(id) {
    const selectedTask = tasks.find((task) => task.id === id)

    const updatedTask = {
      title: selectedTask.title,
      description: selectedTask.description,
      completed: !selectedTask.completed
    }

    try {
      const response = await updateTask(id, updatedTask)

      setTasks(tasks.map((task) =>
        task.id === id ? response.data : task
      ))

    } catch (error) {
      console.error('Error updating task:', error)
      alert('Failed to update task.')
    }
  }



  async function handleDelete(id) {
    try {
      await deleteTask(id)

      setTasks(tasks.filter((task) => task.id !== id))

      alert('Task deleted successfully!')

    } catch (error) {
      console.error('Error deleting task:', error)
      alert('Failed to delete task.')
    }
  }


  return (
    <div className="app">
      <h1>Task Manager</h1>
      <p>Manage your daily tasks in one place.</p>

      <button onClick={() => {
        setEditTaskId(null)
        setTitle('')
        setDescription('')
        setShowForm(true)
      }}>
        Add New Task
      </button>

      {showForm && (
        <form onSubmit={handleSubmit}>
          <input
            type="text"
            placeholder="Enter task title"
            value={title}
            onChange={(event) => setTitle(event.target.value)}
            required
          />

          <textarea
            placeholder="Enter task description"
            value={description}
            onChange={(event) => setDescription(event.target.value)}
          />

          <button type="submit">
            {editTaskId !== null ? 'Update Task' : 'Save Task'}
          </button>

          <button
            type="button"
            onClick={() => {
              setShowForm(false)
              setTitle('')
              setDescription('')
              setEditTaskId(null)
            }}
          >
            Cancel
          </button>
        </form>
      )}

      <div className="task-list">
        {tasks.map((task) => (
          <div className="task" key={task.id}>
            <h3>{task.title}</h3>
            <p>{task.description}</p>

            <span>
              {task.completed ? 'Completed' : 'Pending'}
            </span>

            <div className="task-actions">
              <button onClick={() => handleComplete(task.id)}>
                {task.completed ? 'Mark Pending' : 'Complete'}
              </button>

              <button onClick={() => handleEdit(task)}>
                Edit
              </button>

              <button onClick={() => handleDelete(task.id)}>
                Delete
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default App
