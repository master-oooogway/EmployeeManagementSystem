import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import { getEmployees, deleteEmployee } from '../../api/employees'
import Table from '../../components/Table'
import Modal from '../../components/Modal'

const Employees = () => {
  const [employees, setEmployees] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [showDeleteModal, setShowDeleteModal] = useState(false)
  const [selectedEmployee, setSelectedEmployee] = useState(null)

  useEffect(() => {
    const fetchEmployees = async () => {
      try {
        const data = await getEmployees()
        setEmployees(data)
        setLoading(false)
      } catch (err) {
        setError('Failed to fetch employees')
        setLoading(false)
        console.error(err)
      }
    }
    fetchEmployees()
  }, [])

  const handleDeleteClick = (employee) => {
    setSelectedEmployee(employee)
    setShowDeleteModal(true)
  }

  const handleDeleteConfirm = async () => {
    try {
      await deleteEmployee(selectedEmployee.id)
      setEmployees(employees.filter(emp => emp.id !== selectedEmployee.id))
      setShowDeleteModal(false)
    } catch (err) {
      console.error(err)
      setShowDeleteModal(false)
    }
  }

  const columns = [
    { header: 'ID', accessor: 'id' },
    { header: 'Name', accessor: (row) => `${row.firstName} ${row.lastName}` },
    { header: 'Email', accessor: 'email' },
    { header: 'Phone', accessor: 'phone' },
    { header: 'Department', accessor: (row) => row.department?.departmentName },
    { header: 'Designation', accessor: (row) => row.designation?.title },
    { header: 'Salary', accessor: 'salary' },
    {
      header: 'Actions',
      accessor: (row) => (
        <div className="space-x-2">
          <Link
            to={`/employees/${row.id}`}
            className="text-indigo-600 hover:text-indigo-900"
          >
            View
          </Link>
          <Link
            to={`/employees/edit/${row.id}`}
            className="text-yellow-600 hover:text-yellow-900"
          >
            Edit
          </Link>
          {/* <button
            onClick={() => handleDeleteClick(row)}
            className="text-red-600 hover:text-red-900"
          >
            Delete
          </button> */}
        </div>
      ),
    },
  ]

  if (loading) return <div>Loading...</div>
  if (error) return <div>{error}</div>

  return (
    <div>
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-2xl font-bold text-gray-900">Employees</h1>
        <Link
          to="/employees/new"
          className="px-4 py-2 bg-indigo-600 text-white rounded-md hover:bg-indigo-700"
        >
          Add Employee
        </Link>
      </div>

      <Table data={employees} columns={columns} />

      <Modal
        isOpen={showDeleteModal}
        onClose={() => setShowDeleteModal(false)}
        title="Confirm Delete"
      >
        <p className="mb-4">
          Are you sure you want to delete employee {selectedEmployee?.firstName}{' '}
          {selectedEmployee?.lastName}?
        </p>
        <div className="flex justify-end space-x-3">
          <button
            onClick={() => setShowDeleteModal(false)}
            className="px-4 py-2 border border-gray-300 rounded-md"
          >
            Cancel
          </button>
          <button
            onClick={handleDeleteConfirm}
            className="px-4 py-2 bg-red-600 text-white rounded-md hover:bg-red-700"
          >
            Delete
          </button>
        </div>
      </Modal>
    </div>
  )
}

export default Employees