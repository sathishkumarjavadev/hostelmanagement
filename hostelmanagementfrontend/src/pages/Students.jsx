import { useEffect, useState } from "react";
import {
  getStudents,
  addStudent,
  deleteStudent,
} from "../services/studentService";
import "../styles/students.css";

const Students = () => {
  const [students, setStudents] = useState([]);
  const [name, setName] = useState("");
  const [room, setRoom] = useState("");

  useEffect(() => {
    loadStudents();
  }, []);

  const loadStudents = async () => {
    try {
      const res = await getStudents();
      setStudents(res.data);
    } catch (err) {
      console.error("Error fetching students", err);
    }
  };

  const handleAdd = async () => {
    if (!name || !room) return;

    await addStudent({ name, roomNumber: room });
    setName("");
    setRoom("");
    loadStudents();
  };

  const handleDelete = async (id) => {
    await deleteStudent(id);
    loadStudents();
  };

  return (
    <div className="container fade-in">
      <h2>Students</h2>

      {/* Add Form */}
      <div className="card form">
        <input
          type="text"
          placeholder="Enter Name"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />

        <input
          type="text"
          placeholder="Room Number"
          value={room}
          onChange={(e) => setRoom(e.target.value)}
        />

        <button onClick={handleAdd}>Add Student</button>
      </div>

      {/* Table */}
      <table className="table card">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Room</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {students.map((s) => (
            <tr key={s.id}>
              <td>{s.id}</td>
              <td>{s.name}</td>
              <td>{s.roomNumber}</td>
              <td>
                <button
                  className="delete-btn"
                  onClick={() => handleDelete(s.id)}
                >
                  Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default Students;
