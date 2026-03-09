import { useEffect, useState } from "react";
import type { Category } from "../../types/Category";
import { useNavigate } from "react-router-dom";
import type { UserFromToken } from "../../types/User";
import { decodeToken } from "../../utils/decodeToken";
import {
  deleteCategoryService,
  fetchCategoriesServices,
} from "../../services/CategoriesService";
import "../../css/CategoryList.css";

export default function CategoryList() {
  const [categories, setCategories] = useState<Category[]>([]);

  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const currentUser: UserFromToken | null = token ? decodeToken(token) : null;

  const loadCategories = async () => {
    try {
      const data = await fetchCategoriesServices();
      setCategories(data);
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to load categories");
    }
  };

  const handleDelete = async (id: number) => {
    if (!confirm("Are you sure you want delete this category")) {
      return;
    }

    try {
      await deleteCategoryService(id);
      setCategories((prev) => prev.filter((c) => c.id !== id));
    } catch (error: any) {
      alert(error.response?.data?.message("Failed to delete this category"));
    }
  };

  useEffect(() => {
    loadCategories();
  }, []);

  return (
    <div className="category-list-container">
      <h1 className="category-list-title">Categories</h1>
      {categories.length === 0 && (
        <p className="no-categories">No categories found</p>
      )}

      {categories.map((c) => (
        <div className="category-card" key={c.id}>
          <h3 className="category-name">{c.name}</h3>

          {c.creatorId === currentUser?.id && (
            <div className="category-actions">
              <button
                className="category-button edit"
                onClick={() => navigate(`/categories/edit/${c.id}`)}
              >
                Edit
              </button>

              <button
                className="category-button delete"
                onClick={() => {
                  handleDelete(c.id);
                }}
              >
                Delete
              </button>

              <button
                className="category-button permissions"
                onClick={() => navigate(`/categories/${c.id}/permissions`)}
              >
                Permissions
              </button>
            </div>
          )}
        </div>
      ))}
    </div>
  );
}
