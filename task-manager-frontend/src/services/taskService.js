

import axios from 'axios'

const API_URL = 'http://localhost:8080/api/tasks'

// Get all tasks
export const getAllTasks = () => {
  return axios.get(API_URL)
}

// Create a new task
export const createTask = (task) => {
  return axios.post(API_URL, task)
}


// Update an existing task
export const updateTask = (id, task) => {
  return axios.put(`${API_URL}/${id}`, task)
}

// Delete an existing task
export const deleteTask = (id) => {
  return axios.delete(`${API_URL}/${id}`)
}

