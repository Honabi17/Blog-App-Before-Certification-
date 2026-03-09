import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import {
  fetchPostService,
  updatePostService,
} from "../../services/PostService";
import PostForm from "../../components/form/PostForm";

export default function EditPost() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [form, setForm] = useState<{
    title: string;
    content: string;
    categoryIds: number[];
  } | null>(null);

  useEffect(() => {
    const load = async () => {
      try {
        const post = await fetchPostService(Number(id));

        setForm({
          title: post.title,
          content: post.content,
          categoryIds: post.categoryIds,
        });
      } catch (error: any) {
        const status = error.response?.status;

        if (status === 403) {
          alert("You do not have permissions to edit this post");
          navigate("/posts");
        } else if (status === 404) {
          alert("Post not found");
          navigate("/posts");
        } else {
          alert("Failed to found post");
          navigate("/posts");
          console.log();
        }
      }
    };

    load();
  }, [id]);

  if (!form) {
    return <p>Loading...</p>;
  }

  return (
    <div className="edit-post-container">
      <PostForm
        initialData={form}
        submitLabel="Save"
        onSubmit={async (data) => {
          try {
            await updatePostService(Number(id), data);
            alert("Post updated successfully");
            navigate(`/posts/${id}`);
          } catch (error: any) {
            if (error.response?.status === 403) {
              alert("You do not have permissions to edit this post");
            } else {
              alert("Failed to updated this post");
            }
          }
        }}
        onCancel={() => navigate(`/posts`)}
      />
    </div>
  );
}
