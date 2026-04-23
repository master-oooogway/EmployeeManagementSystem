import { createContext, useContext, useState } from 'react'

const NotificationContext = createContext()

export const NotificationProvider = ({ children }) => {
  const [notification, setNotification] = useState({
    show: false,
    type: '',
    message: ''
  })

  const showNotification = ({ type, message }) => {
    setNotification({ show: true, type, message })
  }

  const hideNotification = () => {
    setNotification({ ...notification, show: false })
  }

  return (
    <NotificationContext.Provider
      value={{ notification, showNotification, hideNotification }}
    >
      {children}
    </NotificationContext.Provider>
  )
}

export const useNotification = () => useContext(NotificationContext)