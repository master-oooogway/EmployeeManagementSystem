import axios from 'axios'

const API_URL = 'http://localhost:8080/api'

const getAuthHeader = () => {
  const token = localStorage.getItem('token')
  return { headers: { Authorization: `Bearer ${token}` } }
}

export const getFamilyMembersByEmployee = async (employeeId) => {
  const response = await axios.get(`${API_URL}/family-members/employee/${employeeId}`, getAuthHeader())
  return response.data
}

export const addFamilyMember = async (employeeId, familyMemberData) => {
  const response = await axios.post(
    `${API_URL}/family-members/employee/${employeeId}`,
    familyMemberData,
    getAuthHeader()
  )
  return response.data
}

export const deleteFamilyMember = async (id) => {
  const response = await axios.delete(`${API_URL}/family-members/${id}`, getAuthHeader())
  return response.data
}