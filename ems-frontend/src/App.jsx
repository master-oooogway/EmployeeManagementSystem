import { BrowserRouter as Router, Routes, Route } from 'react-router-dom'
import { AuthProvider } from './contexts/AuthContext'
import Layout from './components/Layout'
import { ProtectedRoute } from './components/ProtectedRoute'
import ErrorBoundary from './components/ErrorBoundary'
import Login from './pages/Auth/Login'
import Home from './pages/Home'
import Employees from './pages/Employees/Employees'
import EmployeeForm from './pages/Employees/EmployeeForm'
import ViewEmployee from './pages/Employees/ViewEmployee'
import FamilyMemberForm from './pages/Employees/FamilyMemberForm'
import Departments from './pages/Departments/Departments'
import DepartmentForm from './pages/Departments/DepartmentForm'
import ViewDepartment from './pages/Departments/ViewDepartment'
import Designations from './pages/Designations/Designations'
import DesignationForm from './pages/Designations/DesignationForm'
import ViewDesignation from './pages/Designations/ViewDesignation'
import Notification from './components/Notification'

const App = () => {
  return (
    <Router>
      <AuthProvider>
        <ErrorBoundary>
          <Notification />
          <Routes>
            <Route path="/login" element={<Login />} />
            
            <Route element={<ProtectedRoute><Layout /></ProtectedRoute>}>
              <Route path="/" element={<Home />} />
              
              {/* Employees Routes */}
              <Route path="/employees" element={<Employees />} />
              <Route path="/employees/new" element={<EmployeeForm />} />
              <Route path="/employees/edit/:id" element={<EmployeeForm />} />
              <Route path="/employees/:id" element={<ViewEmployee />} />
              <Route 
                path="/employees/:employeeId/family-members/add" 
                element={<FamilyMemberForm />} 
              />
              
              {/* Departments Routes */}
              <Route path="/departments" element={<Departments />} />
              <Route path="/departments/new" element={<DepartmentForm />} />
              <Route path="/departments/edit/:id" element={<DepartmentForm />} />
              <Route path="/departments/:id" element={<ViewDepartment />} />
              
              {/* Designations Routes */}
              <Route path="/designations" element={<Designations />} />
              <Route path="/designations/new" element={<DesignationForm />} />
              <Route path="/designations/edit/:id" element={<DesignationForm />} />
              <Route path="/designations/:id" element={<ViewDesignation />} />
            </Route>
            
            {/* Fallback route */}
            <Route path="*" element={<div>404 Not Found</div>} />
          </Routes>
        </ErrorBoundary>
      </AuthProvider>
    </Router>
  )
}

export default App