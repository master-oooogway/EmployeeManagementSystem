import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import { getDesignations, deleteDesignation } from '../../api/designations'
import Table from '../../components/Table'
import Modal from '../../components/Modal'

const Designations = () => {
  const [designations, setDesignations] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [showDeleteModal, setShowDeleteModal] = useState(false)
  const [selectedDesignation, setSelectedDesignation] = useState(null)

  useEffect(() => {
    const fetchDesignations = async () => {
      try {
        const data = await getDesignations()
        setDesignations(data)
        setLoading(false)
      } catch (err) {
        setError('Failed to fetch designations')
        setLoading(false)
        console.error(err)
      }
    }
    fetchDesignations()
  }, [])

  const handleDeleteClick = (designation) => {
    setSelectedDesignation(designation)
    setShowDeleteModal(true)
  }

  const handleDeleteConfirm = async () => {
    try {
      await deleteDesignation(selectedDesignation.id)
      setDesignations(designations.filter(desig => desig.id !== selectedDesignation.id))
      setShowDeleteModal(false)
    } catch (err) {
      console.error(err)
      setShowDeleteModal(false)
    }
  }

  const columns = [
    { header: 'ID', accessor: 'id' },
    { header: 'Title', accessor: 'title' },
    { header: 'Level', accessor: 'level' },
    { header: 'Description', accessor: 'description' },
    {
      header: 'Actions',
      accessor: (row) => (
        <div className="space-x-2">
          <Link
            to={`/designations/${row.id}`}
            className="text-indigo-600 hover:text-indigo-900"
          >
            View
          </Link>
          <Link
            to={`/designations/edit/${row.id}`}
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
        <h1 className="text-2xl font-bold text-gray-900">Designations</h1>
        <Link
          to="/designations/new"
          className="px-4 py-2 bg-indigo-600 text-white rounded-md hover:bg-indigo-700"
        >
          Add Designation
        </Link>
      </div>

      <Table data={designations} columns={columns} />

      <Modal
        isOpen={showDeleteModal}
        onClose={() => setShowDeleteModal(false)}
        title="Confirm Delete"
      >
        <p className="mb-4">
          Are you sure you want to delete designation {selectedDesignation?.title}?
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

export default Designations