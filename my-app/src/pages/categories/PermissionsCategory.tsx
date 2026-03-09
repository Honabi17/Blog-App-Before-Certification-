import { useNavigate, useParams } from "react-router-dom";
import { giveCategoryPermissionService } from "../../services/CategoriesService";
import { useState } from "react";
import "../../css/Permissions.css";

export default function PermissionsCategory() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [username, setUsername] = useState("");

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    try {
      await giveCategoryPermissionService(Number(id), username);
      alert("Permissions granted successfully");
      navigate("/categories");
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to give permissions");
    }
  };

  return (
    <div className="permissions-container">
      <h1 className="permissions-title">Give Permissions</h1>

      <form className="permissions-form" onSubmit={handleSubmit}>
        <input
          className="permissions-input"
          type="text"
          value={username}
          placeholder="Username..."
          onChange={(e) => setUsername(e.target.value)}
          required
          style={{ padding: "8px", width: "250px" }}
        />

        <button
          className="permissions-btn"
          type="submit"
          style={{
            marginLeft: "10px",
            padding: "8px 12px",
          }}
        >
          Give Access
        </button>
      </form>
    </div>
  );
}
