import { useEffect, useState } from "react";
import API from "../services/api";
import "../styles/dashboard.css";

const Dashboard = () => {
  const [studentsCount, setStudentsCount] = useState(0);
  const [roomStats, setRoomStats] = useState({
    totalRooms: 0,
    totalBeds: 0,
    occupiedBeds: 0,
    availableBeds: 0,
  });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      // Students count (REAL DB)
      const studentRes = await API.get("/students");
      setStudentsCount(studentRes.data?.length || 0);

      // Room stats (REAL API)
      const roomRes = await API.get("/rooms/stats");
      setRoomStats({
        totalRooms: roomRes.data?.totalRooms || 0,
        totalBeds: roomRes.data?.totalBeds || 0,
        occupiedBeds: roomRes.data?.occupiedBeds || 0,
        availableBeds: roomRes.data?.availableBeds || 0,
      });
    } catch (err) {
      console.error("Dashboard API error:", err);
    }
  };

  return (
    <div className="container fade-in">
      <h2>Dashboard</h2>

      <div className="dashboard">
        {/* Students */}
        <div className="dashboard-card students">
          <p>Total Students</p>
          <h3>{studentsCount}</h3>
        </div>

        {/* Rooms */}
        <div className="dashboard-card rooms">
          <p>Total Rooms</p>
          <h3>{roomStats.totalRooms}</h3>
        </div>

        <div className="dashboard-card rooms">
          <p>Total Beds</p>
          <h3>{roomStats.totalBeds}</h3>
        </div>

        <div className="dashboard-card rooms">
          <p>Occupied Beds</p>
          <h3>{roomStats.occupiedBeds}</h3>
        </div>

        <div className="dashboard-card rooms">
          <p>Available Beds</p>
          <h3>{roomStats.availableBeds}</h3>
        </div>

        {/* Fees (still static for now) */}
        <div className="dashboard-card fees">
          <p>Fees Collected</p>
          <h3>₹1,20,000</h3>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
