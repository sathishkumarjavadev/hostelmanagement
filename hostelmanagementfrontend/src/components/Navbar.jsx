import "../styles/navbar.css";

const Navbar = () => {
  return (
    <div className="navbar">
      <div className="nav-title">Hostel Management</div>

      <div className="nav-right">
        <div className="profile">A</div>
        <button className="logout-btn">Logout</button>
      </div>
    </div>
  );
};

export default Navbar;
