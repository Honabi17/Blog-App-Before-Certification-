import type { Comment } from "../../types/Comment";
import type { UserFromToken } from "../../types/User";

interface Props {
  comments: Comment[];
  currentUser: UserFromToken | null;
  onDelete: (id: number) => void;
}
export default function CommentsList({
  comments,
  currentUser,
  onDelete,
}: Props) {
  if (comments.length === 0) {
    return <p>No comments yet</p>;
  }

  return (
    <div>
      {comments.map((comment) => {
        const canDelete =
          currentUser &&
          (currentUser.role === "ROLE_ADMIN" ||
            currentUser.sub === comment.author.username);

        return (
          <div
            key={comment.id}
            style={{
              border: "1px solid #ddd",
              padding: "8px",
              marginBottom: "8px",
            }}
          >
            <p>{comment.content}</p>
            <small>
              By <strong>{comment.author.username}</strong>
              at {comment.commentedAt}
            </small>

            {canDelete && (
              <button
                style={{
                  marginLeft: "10px",
                  color: "red",
                }}
                onClick={() => onDelete(comment.id)}
              >
                Delete
              </button>
            )}
          </div>
        );
      })}
    </div>
  );
}
