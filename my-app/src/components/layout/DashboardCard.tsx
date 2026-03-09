import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import type { Props } from "../../types/DashboardCard";
import "../../css/DashboardCard.css";

export default function DashboardCard({ title, icon, actions }: Props) {
  const navigate = useNavigate();
  const [isMobile, setIsMobile] = useState(false);
  const [open, setOpen] = useState(false);

  useEffect(() => {
    const check = () => setIsMobile(window.innerWidth < 1024);
    check();
    window.addEventListener("resize", check);
    return () => window.removeEventListener("resize", check);
  }, []);

  return (
    <div
      className={`dashboard-card ${open ? "open" : ""}`}
      onMouseEnter={() => !isMobile && setOpen(true)}
      onMouseLeave={() => !isMobile && setOpen(false)}
      onClick={() => isMobile && setOpen(!open)}
    >
      <div>{icon}</div>
      <h3>{title}</h3>

      <div className="submenu">
        {actions.map((a) => (
          <div
            className="submenu-item"
            key={a.label}
            onClick={() => navigate(a.to)}
          >
            {a.label}
          </div>
        ))}
      </div>
    </div>
  );
}
