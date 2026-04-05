import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/Navbar.jsx";
import Sidebar from "./components/Sidebar.jsx";

import Dashboard from "./pages/Dashboard.jsx";
import Students from "./pages/Students.jsx";
import Rooms from "./pages/Rooms.jsx";

import "./styles/global.css";
import "./styles/variables.css";
import "./styles/animations.css";

function App() {
  return (
    <BrowserRouter>
      <div style={{ display: "flex" }}>
        <Sidebar />

        <div style={{ flex: 1 }}>
          <Navbar />

          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/students" element={<Students />} />
            <Route path="/rooms" element={<Rooms />} />
          </Routes>
        </div>
      </div>
    </BrowserRouter>
  );
}

export default App;
