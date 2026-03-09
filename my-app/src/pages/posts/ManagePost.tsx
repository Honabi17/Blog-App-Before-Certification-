import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  deletePostService,
  fetchPostsService,
} from "../../services/PostService";
import "../../css/ManagePost.css";

export default function ManagePosts() {
  const navigate = useNavigate();

  const [posts, setPosts] = useState<any[]>([]);
  const [search, setSearch] = useState("");

  useEffect(() => {
    const load = async () => {
      try {
        const data = await fetchPostsService();
        setPosts(data);
      } catch (error) {
        alert("Failed to load posts");
      }
    };

    load();
  }, []);

  const normalized = search.toLowerCase();

  const filteredPosts = posts.filter(
    (p) =>
      p.title.toLowerCase().includes(normalized) ||
      p.content.toLowerCase().includes(normalized),
  );

  const handleDelete = async (id: number) => {
    if (!confirm("Are you sure you want to delete this post")) {
      return;
    }

    try {
      await deletePostService(id);
      setPosts((prev) => prev.filter((p) => p.id !== id));
    } catch (error: any) {
      alert(error.response?.data?.error || "Failed to delete post");
    }
  };

  return (
    <div className="manage-posts-container">
      <h1 className="manage-posts-title">Manage Posts</h1>

      <div className="manage-posts-topbar">
        <div className="topbar-center">
          <input
            className="manage-posts-search"
            type="text"
            placeholder="Search posts..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
          />

          <button
            className="back-button"
            onClick={() => navigate("/dashboard")}
          >
            Back
          </button>
        </div>
      </div>

      <ul className="posts-grid">
        {filteredPosts.map((post) => (
          <li className="post-card" key={post.id}>
            <h3 className="post-title">{post.title}</h3>
            <p className="post-content-preview">{post.content}</p>

            <div className="post-actions">
              <button
                className="view-button"
                onClick={() => navigate(`/posts/${post.id}`)}
              >
                View
              </button>

              <button
                className="edit-button"
                onClick={() => navigate(`/posts/edit/${post.id}`)}
              >
                Edit
              </button>
              <button
                className="delete-button"
                onClick={() => handleDelete(post.id)}
              >
                Delete
              </button>
            </div>
          </li>
        ))}
      </ul>
    </div>
  );
}
