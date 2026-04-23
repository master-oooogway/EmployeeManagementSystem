import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getGenders = async () => {
  const response = await axios.get(`${API_URL}/genders`, getAuthHeader())
  return response.data
}

export const getGenderById = async (id) => {
  const response = await axios.get(`${API_URL}/genders/${id}`, getAuthHeader())
  return response.data
}