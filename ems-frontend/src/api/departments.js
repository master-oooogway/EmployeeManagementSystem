import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getDepartments = async () => {
  const response = await axios.get(`${API_URL}/departments`, getAuthHeader())
  return response.data
}

export const getDepartmentById = async (id) => {
  const response = await axios.get(`${API_URL}/departments/${id}`, getAuthHeader())
  return response.data
}

export const createDepartment = async (departmentData) => {
  const response = await axios.post(`${API_URL}/departments`, departmentData, getAuthHeader())
  return response.data
}

export const updateDepartment = async (id, departmentData) => {
  const response = await axios.put(`${API_URL}/departments/${id}`, departmentData, getAuthHeader())
  return response.data
}

export const deleteDepartment = async (id) => {
  const response = await axios.delete(`${API_URL}/departments/${id}`, getAuthHeader())
  return response.data
}