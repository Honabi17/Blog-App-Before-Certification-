import { useEffect, useState } from "react";
import {
  deleteCommentService,
  fetchAllCommentsService,
} from "../../services/CommentsService";
import { useNavigate } from "react-router-dom";
import EditComment from "./EditComments";
import "../../css/ManageComments.css";

export default function ManageComments() {
  const [comments, setComments] = useState<any[]>([]);
  const [editingComment, setEditingComment] = useState<any | null>(null);
  const navigate = useNavigate();

  useEffect(() => {
    const load = async () => {
      try {
        const data = await fetchAllCommentsService();
        setComments(data);
      } catch (error: any) {
        alert(error.response?.data?.error || "Failed to load comments");
      }
    };
    load();
  }, []);

  const handleDelete = async (id: number) => {
    if (!confirm("Are you sure do you want to delete this comment")) {
      return;
    }

    try {
      await deleteCommentService(id);
      alert("Comment deleted");

      setComments((prev) => prev.filter((c) => c.id !== id));
    } catch (error: any) {
      alert(error.response?.data?.message || "Failed to delete this comment");
    }
  };

  return (
    <div className="manage-comments-container">
      <h1 className="manage-comments-title">Manage Comments</h1>
      <button
        className="manage-comments-back"
        onClick={() => navigate("/dashboard")}
      >
        Back
      </button>

      {comments.map((c) => (
        <div className="manage-comment-card" key={c.id}>
          {editingComment?.id === c.id ? (
            <EditComment
              comment={c}
              onCancel={() => setEditingComment(null)}
              onSave={(id, newContent) => {
                setComments((prev) =>
                  prev.map((comment) =>
                    comment.id === id
                      ? {
                          ...comment,
                          content: newContent,
                          editedAt: new Date().toISOString(),
                          editedByUsername: "You",
                        }
                      : comment,
                  ),
                );
                setEditingComment(null);
              }}
            />
          ) : (
            <>
              <p>
                <strong>Author:</strong> {c.authorUsername}
              </p>
              <p>
                <strong>Post:</strong> {c.postTitle}
              </p>
              <p>
                <strong>Content:</strong> {c.content}
              </p>
              <p>
                <strong>Date:</strong>{" "}
                {new Date(c.commentedAt).toLocaleString()}
              </p>

              {c.editedAt && (
                <p className="manage-comment-info">
                  Edited by {c.editedByUsername} on{" "}
                  {new Date(c.editedAt).toLocaleString()}
                </p>
              )}
              <div className="manage-comment-buttons">
                <button
                  className="manage-comment-btn edit"
                  onClick={() => setEditingComment(c)}
                >
                  Edit
                </button>
                <button
                  className="manage-comment-btn delete"
                  onClick={() => handleDelete(c.id)}
                >
                  Delete
                </button>
              </div>
            </>
          )}
        </div>
      ))}
    </div>
  );
}
