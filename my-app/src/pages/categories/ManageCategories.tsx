import { useNavigate } from "react-router-dom";
import CategoryList from "./CategoryList";
import "../../css/ManageCategories.css";

export default function ManageCategories() {
  const navigate = useNavigate();

  return (
    <div className="manage-categories-container">
      <h1 className="manage-categories-title">Manage Categories</h1>

      <div className="manage-categories-buttons">
        <button
          className="manage-categories-btn-create"
          onClick={() => navigate("/categories/new")}
        >
          Create
        </button>

        <button
          className="manage-categories-btn cancel"
          onClick={() => navigate("/dashboard")}
        >
          Cancel
        </button>
      </div>

      <CategoryList />
    </div>
  );
}
