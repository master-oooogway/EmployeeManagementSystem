import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getMaritalStatuses = async () => {
  const response = await axios.get(`${API_URL}/marital-statuses`, getAuthHeader())
  return response.data
}