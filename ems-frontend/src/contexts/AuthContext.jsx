import { createContext, useContext, useState, useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { login } from '../api/auth'
import { useNotification } from './NotificationContext'

const AuthContext = createContext()

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null)
  const [token, setToken] = useState(localStorage.getItem('token') || null)
  const navigate = useNavigate()

  const { showNotification } = useNotification()

  const handleLogin = async (credentials) => {
    try {
      const { accessToken } = await login(credentials)
      setToken(accessToken)
      localStorage.setItem('token', accessToken)
      setUser({ username: credentials.username })
      showNotification({
        type: 'success',
        message: 'Logged in successfully!'
      })
      navigate('/')
    } catch (error) {
      showNotification({
        type: 'error',
        message: 'Invalid credentials'
      })
      throw error
    }
  }

  const logout = () => {
    setToken(null)
    setUser(null)
    localStorage.removeItem('token')
    navigate('/login')
  }

  useEffect(() => {
    if (token) {
      // You might want to validate the token here
      setUser({ username: 'Admin' }) // Simplified for demo
    }
  }, [token])

  return (
    <AuthContext.Provider value={{ user, token, login: handleLogin, logout }}>
      {children}
    </AuthContext.Provider>
  )
}

export const useAuth = () => useContext(AuthContext)