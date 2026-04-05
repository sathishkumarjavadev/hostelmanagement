import "./styles/dashboard.css";

const Dashboard = () => {
  return (
    <div className="container fade-in">
      <h2>Dashboard</h2>

      <div className="dashboard">
        <div className="dashboard-card students">
          <p>Total Students</p>
          <h3>120</h3>
        </div>

        <div className="dashboard-card rooms">
          <p>Available Rooms</p>
          <h3>45</h3>
        </div>

        <div className="dashboard-card fees">
          <p>Fees Collected</p>
          <h3>₹1,20,000</h3>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
