import { useEffect, useState } from "react";
import type { Category } from "../../types/Category";
import { useNavigate, useParams } from "react-router-dom";
import {
  fetchCategoryByIdService,
  updateCategoryService,
} from "../../services/CategoriesService";
import CategoryForm from "../../components/form/CategoryForm";
import "../../css/EditCategories.css";

export default function EditCategory() {
  const [category, setCategory] = useState<Category | null>(null);

  const navigate = useNavigate();

  const { id } = useParams();

  const loadCategory = async () => {
    try {
      const data = await fetchCategoryByIdService(Number(id));
      setCategory(data);
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to load category");
    }
  };

  const handleUpdate = async (name: string) => {
    try {
      await updateCategoryService(Number(id), name);
      alert("Category updated successfully");
      navigate("/categories");
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to update category");
    }
  };

  useEffect(() => {
    loadCategory();
  }, []);

  if (!category) {
    return <p>Loading...</p>;
  }

  return (
    <div className="edit-category-container">
      <h1 className="edit-category-title">Edit Category</h1>

      <CategoryForm
        initialName={category.name}
        buttonLabel="Save"
        onSubmit={handleUpdate}
      />
    </div>
  );
}
