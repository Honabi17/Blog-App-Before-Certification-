import { useEffect, useState } from "react";
import { fetchCategoriesServices } from "../../services/CategoriesService";
import "../../css/PostForm.css";

interface PostFormProps {
  initialData: {
    title: string;
    content: string;
    categoryIds: number[];
  };

  onSubmit: (data: {
    title: string;
    content: string;
    categoryIds: number[];
  }) => Promise<void>;
  submitLabel?: string;
  onCancel?: () => void;
}

export default function PostForm({
  initialData,
  onSubmit,
  submitLabel = "Save",
  onCancel,
}: PostFormProps) {
  const [categories, setCategories] = useState<{ id: number; name: string }[]>(
    [],
  );
  const [form, setForm] = useState(initialData);

  useEffect(() => {
    const load = async () => {
      const categories = await fetchCategoriesServices();
      setCategories(categories);
    };
    load();
  }, []);

  const handleCategoryToggle = (id: number) => {
    setForm((prev) => ({
      ...prev,
      categoryIds: prev.categoryIds.includes(id)
        ? prev.categoryIds.filter((c) => c !== id)
        : [...prev.categoryIds, id],
    }));
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!form.title || !form.content || form.categoryIds.length === 0) {
      alert("Please fill all fields and select at least one category");
      return;
    }
    await onSubmit(form);
  };

  return (
    <form className="post-form-container" onSubmit={handleSubmit}>
      <div className="post-form-card">
        <h1 className="post-form-title">{submitLabel} Post</h1>

        <label className="post-form-label">Title</label>
        <input
          className="post-form-input"
          type="text"
          placeholder="Title..."
          value={form.title}
          onChange={(e) => setForm({ ...form, title: e.target.value })}
        />

        <label className="post-form-label">Content</label>
        <textarea
          className="post-form-textarea"
          placeholder="Content..."
          value={form.content}
          onChange={(e) => setForm({ ...form, content: e.target.value })}
        />

        <label className="post-form-label">Categories</label>
        <div className="post-form-categories">
          {categories.map((c) => (
            <label className="post-form-category-item" key={c.id}>
              <input
                type="checkbox"
                checked={form.categoryIds.includes(c.id)}
                onChange={() => handleCategoryToggle(c.id)}
              />
              {c.name}
            </label>
          ))}
        </div>
        <div className="post-form-buttons">
          <button className="post-form-submit" type="submit">
            {submitLabel}
          </button>

          {onCancel && (
            <button
              className="post-form-cancel"
              type="button"
              onClick={onCancel}
            >
              Cancel
            </button>
          )}
        </div>
      </div>
    </form>
  );
}
