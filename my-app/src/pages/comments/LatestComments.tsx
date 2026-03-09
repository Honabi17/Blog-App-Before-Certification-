import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { fetchCommentsService } from "../../services/CommentsService";
import "../../css/LatestComments.css";

export default function LatestComments() {
  const navigate = useNavigate();
  const [latest, setLatest] = useState<any[]>([]);

  useEffect(() => {
    const load = async () => {
      try {
        const data = await fetchCommentsService();

        const grouped = Object.values(
          data.reduce((acc: any, comment: any) => {
            const postId = comment.postId;

            if (!acc[postId]) {
              acc[postId] = comment;
            }

            if (
              new Date(comment.commentedAt) > new Date(acc[postId].commentedAt)
            ) {
              acc[postId] = comment;
            }

            return acc;
          }, {}),
        );

        setLatest(grouped);
      } catch (error: any) {
        alert(error.response?.data?.error || "Failed to load comments");
      }
    };

    load();
  }, []);

  return (
    <div className="latest-comments-container">
      <h1 className="latest-comments-title">Latest Comments</h1>

      <button
        className="latest-comments-back"
        onClick={() => navigate("/dashboard")}
      >
        Back
      </button>

      {latest.map((c) => (
        <div className="latest-comment-card" key={c.id}>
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
            <strong>Date:</strong> {new Date(c.commentedAt).toLocaleString()}
          </p>

          <button
            className="latest-comment-btn"
            onClick={() => navigate(`/posts/${c.postId}`)}
          >
            View Post
          </button>
        </div>
      ))}
    </div>
  );
}
