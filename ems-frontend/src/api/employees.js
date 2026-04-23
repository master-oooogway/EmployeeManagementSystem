import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

// Enhanced auth header function
const getAuthHeader = () => {
  const token = localStorage.getItem('token');
  if (!token) {
    console.error('No JWT token found in localStorage');
    throw new Error('Authentication token missing');
  }
  return { 
    headers: { 
      Authorization: `Bearer ${token}`,
      'Content-Type': 'application/json'
    } 
  };
};

// Helper for error handling
const handleRequest = async (request) => {
  try {
    const response = await request();
    console.debug('API Response:', response.data);
    return response.data;
  } catch (error) {
    console.error('API Error:', {
      url: error.config?.url,
      status: error.response?.status,
      message: error.message,
      response: error.response?.data
    });
    
    // You can add specific error handling here
    if (error.response?.status === 401) {
      // Handle unauthorized (token expired)
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    
    throw error; // Re-throw for components to handle
  }
};

export const getEmployees = async () => {
  return handleRequest(() => axios.get(`${API_URL}/employees`, getAuthHeader()));
};

export const getEmployeeById = async (id) => {
  return handleRequest(() => axios.get(`${API_URL}/employees/${id}`, getAuthHeader()));
};

export const createEmployee = async (employeeData) => {
  return handleRequest(() => axios.post(
    `${API_URL}/employees`, 
    employeeData, 
    getAuthHeader()
  ));
};

export const updateEmployee = async (id, employeeData) => {
  return handleRequest(() => axios.put(
    `${API_URL}/employees/${id}`,
    employeeData,
    getAuthHeader()
  ));
};

export const deleteEmployee = async (id) => {
  return handleRequest(() => axios.delete(
    `${API_URL}/employees/${id}`,
    getAuthHeader()
  ));
};

export const getEmployeesByDepartment = async (departmentId) => {
  return handleRequest(() => axios.get(
    `${API_URL}/employees/department/${departmentId}`,
    getAuthHeader()
  ));
};