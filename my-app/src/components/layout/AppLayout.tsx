import Sidebar from "./Sidebar";
import Header from "./Header";
import { Outlet } from "react-router-dom";
import "../../css/AppLayout.css";
import { useState } from "react";

export default function AppLayout() {
  const [open, setOpen] = useState(false);
  return (
    <div className="layout">
      <Sidebar isOpen={open} />
      <Header>
        <button className="menu-btn" onClick={() => setOpen(!open)}>
          ☰
        </button>
      </Header>

      <div className="content-area">
        <main className="page-content">
          <Outlet />
        </main>
      </div>
    </div>
  );
}
