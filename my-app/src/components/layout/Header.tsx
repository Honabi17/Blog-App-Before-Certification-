import { useEffect, useState } from "react";
import { decodeToken } from "../../utils/decodeToken";
import type { UserFromToken } from "../../types/User";
import "../../css/Header.css";

function toggleTheme() {
  document.body.classList.toggle("dark");

  const isDark = document.body.classList.contains("dark");
  localStorage.setItem("theme", isDark ? "dark" : "light");
}

export default function Header({ children }) {
  const [username] = useState(() => {
    const token = localStorage.getItem("token");
    if (!token) {
      return "User";
    }

    const decoded: UserFromToken | null = decodeToken(token);
    return decoded?.sub ?? "User";
  });

  useEffect(() => {
    const saved = localStorage.getItem("theme");
    if (saved === "dark") {
      document.body.classList.add("dark");
    }
  }, []);

  return (
    <header className="header">
      <div className="header-left">{children}</div>

      <div className="header-right">
        <span className="header-user">Hi, {username}</span>

        <button className="theme-toggle" onClick={toggleTheme}>
          🌓
        </button>
      </div>
    </header>
  );
}
