import { useNavigate } from "react-router-dom";
import CategoryForm from "../../components/form/CategoryForm";
import { createCategoryService } from "../../services/CategoriesService";
import "../../css/CreateCategory.css";

export default function CreateCategory() {
  const navigate = useNavigate();

  const handleCreate = async (name: string) => {
    await createCategoryService(name);
    navigate("/categories");
  };

  return (
    <div className="create-category-container">
      <h1 className="create-category-title">Create Category</h1>

      <CategoryForm buttonLabel="Create" onSubmit={handleCreate} />
      <button onClick={() => navigate("/dashboard")} className="back-button">
        Back
      </button>
    </div>
  );
}
