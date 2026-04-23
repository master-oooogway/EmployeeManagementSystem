import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getEmployeeStatuses = async () => {
  const response = await axios.get(`${API_URL}/employee-statuses`, getAuthHeader())
  return response.data
}

export const getEmployeeStatusById = async (id) => {
  const response = await axios.get(`${API_URL}/employee-statuses/${id}`, getAuthHeader())
  return response.data
}