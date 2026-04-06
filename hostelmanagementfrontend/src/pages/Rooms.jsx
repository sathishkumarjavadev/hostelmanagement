import { useEffect, useState } from "react";
import API from "../services/api";
import "../styles/rooms.css";

const Rooms = () => {
  const [students, setStudents] = useState([]);
  const [allBeds, setAllBeds] = useState([]);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    const res = await API.get("/students");
    setStudents(res.data);

    const beds = [];
    let row = "A".charCodeAt(0);

    for (let i = 0; i < 10; i++) {
      for (let j = 1; j <= 4; j++) {
        beds.push(String.fromCharCode(row) + j);
      }
      row++;
    }

    setAllBeds(beds);
  };

  const assignBed = async (bed) => {
    const name = prompt("Enter student name:");

    if (!name) return;

    try {
      await API.post("/students/assign-bed", {
        name,
        bedNumber: bed,
      });

      alert("Bed Assigned Successfully 🚀");
      loadData(); // refresh UI
    } catch (err) {
      alert("Bed already occupied ❌");
    }
  };

  const occupiedBeds = students.map((s) => s.bedNumber);

  return (
    <div className="container fade-in">
      <h2>Click to Assign Bed</h2>

      <div className="room-grid">
        {allBeds.map((bed) => (
          <div
            key={bed}
            className={`bed-box ${
              occupiedBeds.includes(bed) ? "red" : "green"
            }`}
            onClick={() => assignBed(bed)}
          >
            {bed}
          </div>
        ))}
      </div>
    </div>
  );
};

export default Rooms;
