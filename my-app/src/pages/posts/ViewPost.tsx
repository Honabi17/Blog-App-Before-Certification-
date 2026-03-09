import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { fetchPostService } from "../../services/PostService";
import { useAuth } from "../../hooks/useAuth";
import {
  createCommentService,
  fetchCommentsByPostService,
} from "../../services/CommentsService";
import "../../css/ViewPost.css";

export default function ViewPost() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();

  const [post, setPost] = useState<{
    title: string;
    content: string;
    categoryIds: number[];
    author: number;
    authorUsername: string;
  } | null>(null);

  const [comments, setComments] = useState<any[]>([]);
  const [newComment, setNewComment] = useState("");

  useEffect(() => {
    const load = async () => {
      try {
        const data = await fetchPostService(Number(id));

        setPost({
          title: data.title,
          content: data.content,
          categoryIds: data.categoryIds,
          author: data.authorId,
          authorUsername: data.authorUsername,
        });
      } catch (error: any) {
        const status = error.response?.status;

        if (status === 403) {
          alert("You do not have permissions to view this post");
        } else if (status === 404) {
          alert("Post not found");
        } else {
          alert("Unexpected error landing post");
        }
        navigate("/posts");
      }
    };
    load();
  }, [id, navigate]);

  useEffect(() => {
    const loadComments = async () => {
      try {
        const data = await fetchCommentsByPostService(Number(id));
        setComments(data);
      } catch (error: any) {
        alert(error.response?.data?.error || "Failed to load comments");
      }
    };
    loadComments();
  }, [id]);

  const handleAddComment = async () => {
    if (newComment.trim().length === 0) {
      alert("Comment cannot be empty");
      return;
    }

    try {
      const dto = {
        content: newComment,
        postId: Number(id),
      };

      const created = await createCommentService(dto);

      setComments((prev) => [...prev, created]);
      setNewComment("");
    } catch (error: any) {
      alert(error.response?.data?.error || "Failed to add comment");
    }
  };

  if (!post) {
    return <p>Loading...</p>;
  }

  return (
    <div className="view-post-container">
      <div className="view-post-card">
        <h1 className="view-post-title">{post.title}</h1>

        <p className="view-post-meta">
          <strong>Author:</strong> {post.authorUsername}
        </p>

        <p className="view-post-content">{post.content}</p>

        <div className="view-post-buttons">
          <button
            className="view-post-btn edit"
            onClick={() => navigate(`/posts/edit/${id}`)}
          >
            Edit
          </button>

          <button
            className="view-post-btn back"
            onClick={() => navigate("/posts")}
          >
            Back
          </button>
        </div>
      </div>

      <h2 className="comments-section-title">Comments</h2>

      {comments.length === 0 && <p>No comments yet...</p>}

      {comments.map((c) => (
        <div key={c.id} className="comment-card">
          <p>
            <strong>{c.authorUsername}</strong>
          </p>
          <p>{c.content}</p>
          <p className="comment-date">
            {new Date(c.commentedAt).toLocaleString()}
          </p>
        </div>
      ))}

      {user && (
        <div className="add-comment-container">
          <h3 className="add-comment-title">Add a comment</h3>

          <textarea
            className="add-comment-textarea"
            value={newComment}
            onChange={(e) => setNewComment(e.target.value)}
            placeholder="Write a comment..."
          />

          <button className="add-comment-btn" onClick={handleAddComment}>
            Submit
          </button>
        </div>
      )}
    </div>
  );
}
