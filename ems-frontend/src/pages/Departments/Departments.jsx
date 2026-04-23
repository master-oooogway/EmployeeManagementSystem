import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import { getDepartments, deleteDepartment } from '../../api/departments'
import Table from '../../components/Table'
import Modal from '../../components/Modal'

const Departments = () => {
  const [departments, setDepartments] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [showDeleteModal, setShowDeleteModal] = useState(false)
  const [selectedDepartment, setSelectedDepartment] = useState(null)

  useEffect(() => {
    const fetchDepartments = async () => {
      try {
        const data = await getDepartments()
        setDepartments(data)
        setLoading(false)
      } catch (err) {
        setError('Failed to fetch departments')
        setLoading(false)
        console.error(err)
      }
    }
    fetchDepartments()
  }, [])

  const handleDeleteClick = (department) => {
    setSelectedDepartment(department)
    setShowDeleteModal(true)
  }

  const handleDeleteConfirm = async () => {
    try {
      await deleteDepartment(selectedDepartment.id)
      setDepartments(departments.filter(dept => dept.id !== selectedDepartment.id))
      setShowDeleteModal(false)
    } catch (err) {
      console.error(err)
      setShowDeleteModal(false)
    }
  }

  const columns = [
    { header: 'ID', accessor: 'id' },
    { header: 'Name', accessor: 'departmentName' },
    { header: 'Description', accessor: 'departmentDescription' },
    {
      header: 'Actions',
      accessor: (row) => (
        <div className="space-x-2">
          <Link
            to={`/departments/${row.id}`}
            className="text-indigo-600 hover:text-indigo-900"
          >
            View
          </Link>
          <Link
            to={`/departments/edit/${row.id}`}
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
        <h1 className="text-2xl font-bold text-gray-900">Departments</h1>
        <Link
          to="/departments/new"
          className="px-4 py-2 bg-indigo-600 text-white rounded-md hover:bg-indigo-700"
        >
          Add Department
        </Link>
      </div>

      <Table data={departments} columns={columns} />

      <Modal
        isOpen={showDeleteModal}
        onClose={() => setShowDeleteModal(false)}
        title="Confirm Delete"
      >
        <p className="mb-4">
          Are you sure you want to delete department {selectedDepartment?.departmentName}?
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

export default Departments