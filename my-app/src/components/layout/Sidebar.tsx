import { useNavigate } from "react-router-dom";
import "../../css/Sidebar.css";

export default function Sidebar({ isOpen }: { isOpen: boolean }) {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <aside className={`sidebar ${isOpen ? "open" : ""}`}>
      <button
        className="sidebar-btn primary"
        onClick={() => navigate("/dashboard")}
      >
        Dashboard
      </button>

      <button
        className="sidebar-btn primary"
        onClick={() => navigate("/posts")}
      >
        Posts
      </button>

      <button
        className="sidebar-btn primary"
        onClick={() => navigate("/categories")}
      >
        Categories
      </button>

      <button
        className="sidebar-btn primary"
        onClick={() => navigate("/comments")}
      >
        Comments
      </button>

      <button
        className="sidebar-btn primary"
        onClick={() => navigate("/stats/posts")}
      >
        Statistics
      </button>

      <button className="sidebar-btn logout" onClick={logout}>
        Logout
      </button>
    </aside>
  );
}
