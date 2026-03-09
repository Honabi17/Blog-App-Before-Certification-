import DashboardCard from "../components/layout/DashboardCard";
import { decodeToken } from "../utils/decodeToken";
import "../css/Dashboard.css";

export default function Dashboard() {
  const token = localStorage.getItem("token");
  const user = token ? decodeToken(token) : null;

  const myStaticsAdmin = user !== null;

  return (
    <main className="dashboard">
      <h1>Dashboard</h1>
      <p>Welcome to your blog's control panel.</p>

      <div className="dashboard-grid">
        <DashboardCard
          title="Posts"
          icon="📝"
          actions={[
            { label: "Create Post", to: "/posts/new" },
            { label: "Manage Post", to: "/posts/" },
          ]}
        />

        <DashboardCard
          title="Categories"
          icon="📂"
          actions={[
            { label: "Create Categories", to: "/categories/new" },
            { label: "Manage Categories", to: "/categories" },
          ]}
        />

        <DashboardCard
          title="Comments"
          icon="💬"
          actions={[
            { label: "Manage Comments", to: "/comments/moderate" },
            { label: "Latest Comments", to: "/comments" },
          ]}
        />

        {myStaticsAdmin && (
          <DashboardCard
            title="Statistics"
            icon="📊"
            actions={[
              { label: "Post per Categories", to: "/stats/posts" },
              { label: "Activity", to: "/stats/activity" },
            ]}
          />
        )}
      </div>
    </main>
  );
}
