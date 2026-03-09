import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../../api";
import type { Post } from "../../types/Post";
import type { UserFromToken } from "../../types/User";
import { decodeToken } from "../../utils/decodeToken";
import "../../css/PostList.css";

export default function PostsList() {
  const [posts, setPosts] = useState<Post[]>([]);

  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  const currentUser: UserFromToken | null = token ? decodeToken(token) : null;

  const fetchPosts = async () => {
    try {
      const { data } = await api.get<Post[]>("/posts");
      setPosts(data);
    } catch (error: any) {
      const message = error.response?.data?.message || "Failed to load posts";
      alert(message);
    }
  };

  const handleDelete = async (id: number) => {
    if (!confirm("Are you sure you want delete this posts?")) {
      return;
    }
    try {
      await api.delete(`/posts/${id}`);
      setPosts((prev) => prev.filter((p) => p.id !== id));
    } catch (error: any) {
      const message = error.response?.data?.message || "Failed to delete post";
      alert(message);
    }
  };

  useEffect(() => {
    const load = async () => {
      await fetchPosts();
    };
    load();
  }, []);

  return (
    <div className="posts-list-container">
      <h1 className="posts-list-title">Posts</h1>

      <button className="posts-list-reload" onClick={fetchPosts}>
        Reload
      </button>

      {posts.length === 0 && <p>No posts found.</p>}

      {posts.map((post) => (
        <div className="post-card" key={post.id}>
          <h3>{post.title}</h3>
          <p>{post.content.substring(0, 100)}...</p>

          <div className="post-card-buttons">
            <button
              className="post-btn view"
              onClick={() => navigate(`/posts/${post.id}`)}
            >
              View
            </button>

            {post.author?.id === currentUser?.id && (
              <>
                <button
                  className="post-btn edit"
                  onClick={() => navigate(`/posts/edit/${post.id}`)}
                >
                  Edit
                </button>

                <button
                  className="post-btn delete"
                  onClick={() => handleDelete(post.id)}
                >
                  Delete
                </button>
              </>
            )}
          </div>
        </div>
      ))}
    </div>
  );
}
