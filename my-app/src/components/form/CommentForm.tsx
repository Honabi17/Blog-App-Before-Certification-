import { useState } from "react";

export default function CommentForm({
  onSubmit,
}: {
  onSubmit: (content: string) => void;
}) {
  const [content, setContent] = useState("");

  const handleSubmit = () => {
    if (content.trim() === "") {
      alert("Comment cannot be empty");
      return;
    }

    onSubmit(content);
    setContent("");
  };

  return (
    <div>
      <h2>Add a comment</h2>

      <textarea
        value={content}
        onChange={(e) => setContent(e.target.value)}
        rows={4}
        style={{ width: "100%", marginBottom: "10px" }}
      />

      <button onClick={handleSubmit}>Submit</button>

      <hr />
    </div>
  );
}
