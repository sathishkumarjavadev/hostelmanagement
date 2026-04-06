import { Link } from "react-router-dom";
import "../styles/sidebar.css";

const Sidebar = () => {
  return (
    <div className="sidebar">
      <h2 className="logo">Hostel</h2>

      <Link to="/" className="sidebar-item">
        Dashboard
      </Link>
      <Link to="/students" className="sidebar-item">
        Students
      </Link>
      <Link to="/rooms" className="sidebar-item">
        Rooms
      </Link>
    </div>
  );
};

export default Sidebar;
