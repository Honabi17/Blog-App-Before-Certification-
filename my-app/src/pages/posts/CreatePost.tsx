import { useNavigate } from "react-router-dom";
import type { UserFromToken } from "../../types/User";
import { createPostService } from "../../services/PostService";
import { decodeToken } from "../../utils/decodeToken";
import PostForm from "../../components/form/PostForm";
import "../../css/CreatePost.css";

export default function CreatePost() {
  const navigate = useNavigate();

  const token = localStorage.getItem("token");
  const currentUser: UserFromToken | null = token ? decodeToken(token) : null;

  return (
    <div className="create-post-container">
      <PostForm
        initialData={{
          title: "",
          content: "",
          categoryIds: [],
        }}
        submitLabel="Create"
        onSubmit={async (data) => {
          await createPostService({
            ...data,
            authorId: currentUser?.id,
          });

          alert("Post created successfully");
          navigate("/posts");
        }}
        onCancel={() => navigate("/dashboard")}
      />
    </div>
  );
}
