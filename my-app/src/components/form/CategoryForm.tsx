import { useState } from "react";
import type { CategoryFormProps } from "../../types/CategoryFormProps";
import "../../css/CategoryForm.css";

export default function CategoryForm({
  initialName = "",
  buttonLabel,
  onSubmit,
}: CategoryFormProps) {
  const [name, setName] = useState(initialName);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    await onSubmit(name);
  };

  return (
    <form className="category-form" onSubmit={handleSubmit}>
      <input
        className="category-input"
        type="text"
        placeholder="Category name..."
        value={name}
        onChange={(e) => setName(e.target.value)}
        required
        style={{
          padding: "8px",
          width: "250px",
        }}
      />
      <button type="submit" className="category-submit">
        {buttonLabel}
      </button>
    </form>
  );
}
