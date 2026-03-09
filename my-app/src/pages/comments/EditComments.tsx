import { useState } from "react";
import { editCommentService } from "../../services/CommentsService";
import "../../css/EditComments.css";

export default function EditComment({ comment, onCancel, onSave }) {
  const [content, setContent] = useState(comment.content);

  const handleSave = async () => {
    try {
      await editCommentService(comment.id, { content });
      onSave(comment.id, content);
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to update comment");
    }
  };

  return (
    <div className="edit-comment-container">
      <h3 className="edit-comment-title">Edit Comment</h3>

      {comment.editedAt && (
        <p className="edit-comment-info">
          This comment was previously edited by
          <strong>{comment.editedByUsername}</strong>
          on {new Date(comment.editedAt).toLocaleString()}
        </p>
      )}
      <textarea
        className="edit-comment-textarea"
        value={content}
        onChange={(e) => setContent(e.target.value)}
        rows={4}
      />

      <div className="edit-comment-buttons"></div>
      <button className="edit-comment-btn save" onClick={handleSave}>
        Save
      </button>

      <button className="edit-comment-btn cancel" onClick={onCancel}>
        Cancel
      </button>
    </div>
  );
}
