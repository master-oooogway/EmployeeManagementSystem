import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getDesignations = async () => {
  const response = await axios.get(`${API_URL}/designations`, getAuthHeader())
  return response.data
}

export const getDesignationById = async (id) => {
  const response = await axios.get(`${API_URL}/designations/${id}`, getAuthHeader())
  return response.data
}

export const createDesignation = async (designationData) => {
  const response = await axios.post(`${API_URL}/designations`, designationData, getAuthHeader())
  return response.data
}

export const updateDesignation = async (id, designationData) => {
  const response = await axios.put(`${API_URL}/designations/${id}`, designationData, getAuthHeader())
  return response.data
}

export const deleteDesignation = async (id) => {
  const response = await axios.delete(`${API_URL}/designations/${id}`, getAuthHeader())
  return response.data
}