import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import api from "../../api";
import type { Post } from "../../types/Post";
import CommentForm from "../../components/form/CommentForm";
import CommentsList from "../../components/form/CommentsList";
import { decodeToken } from "../../utils/decodeToken";
import type { UserFromToken } from "../../types/User";
import "../../css/PostDetails.css";

export default function PostDetails() {
  const { id } = useParams();
  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const currentUser: UserFromToken | null = token ? decodeToken(token) : null;

  const [post, setPost] = useState<Post | null>(null);

  const fetchPost = async () => {
    try {
      const { data } = await api.get(`/posts/${id}`);
      setPost(data);
    } catch (error: any) {
      const message = error.response?.data?.message || "Failed to load post";
      alert(message);
    }
  };

  const handleDelete = async () => {
    if (!confirm("Are you sure you want to delete this post?")) {
      return;
    }

    try {
      await api.delete(`/posts/${id}`);
      navigate("/posts");
    } catch (error: any) {
      const message = error.response?.data?.message || "Failed to delete post";
      alert(message);
    }
  };

  const handleCreateComment = async (content: string) => {
    try {
      await api.post("/comments", {
        content,
        postId: id,
      });
      fetchPost();
    } catch (error: any) {
      const message =
        error.response?.data?.message || "Failed to create comment";
      alert(message);
    }
  };

  const handleDeleteComment = async (commentedId: number) => {
    try {
      await api.delete(`/api/comments/${commentedId}`);
      fetchPost();
    } catch (error) {
      console.log(error);
      alert("Failed to delete comment");
    }
  };

  useEffect(() => {
    const load = async () => {
      await fetchPost();
    };
    load();
  }, []);

  if (!post) {
    return <p>Loading...</p>;
  }

  return (
    <div className="post-details-container">
      <div className="post-details-card">
        <h1 className="post-details-title">{post.title}</h1>

        <p className="post-details-meta">
          <strong>Author:</strong> {post.author?.username}
        </p>

        <p className="post-details-meta">
          <strong>Published:</strong> {post.publishedAt}
        </p>

        <p className="post-details-content">{post.content}</p>

        <div className="post-details-buttons">
          <button className="post-btn back" onClick={() => navigate("/posts")}>
            Back
          </button>

          {post.author?.id === currentUser?.id && (
            <button className="post-btn delete" onClick={handleDelete}>
              Delete
            </button>
          )}
        </div>
      </div>

      <CommentForm onSubmit={handleCreateComment} />

      <h2 className="comments-section-title">Comments</h2>

      <CommentsList
        comments={post.comments}
        currentUser={currentUser}
        onDelete={handleDeleteComment}
      />
    </div>
  );
}
