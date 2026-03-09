import { useEffect, useState } from "react";
import { fetchCategory } from "../../services/StatsServices";
import Sidebar from "../../components/layout/Sidebar";
import Header from "../../components/layout/Header";
import "../../css/StatsActivity.css";

export default function StatsActivity() {
  const [activity, setActivity] = useState<any | null>(null);

  useEffect(() => {
    async function load() {
      const result = await fetchCategory();
      setActivity(result);
    }
    load();
  }, []);

  if (!activity) {
    return <p>Loading...</p>;
  }

  return (
    <div className="stats-activity-layout">
      <Sidebar />

      <div className="stats-activity-content">
        <Header />

        <main className="stats-activity-main">
          <h1 className="stats-activity-title">User Activity</h1>
          <p className="stats-activity-subtitle">
            Your posting and commenting history over time
          </p>

          <section className="stats-section">
            <h2>Posts per Month</h2>

            {activity.posts && Object.keys(activity.posts).length > 0 ? (
              Object.entries(activity.posts).map(([month, count]) => (
                <p key={month} className="stats-line">
                  <strong>{month}</strong>: {count} posts
                </p>
              ))
            ) : (
              <p>No posts found</p>
            )}
          </section>

          <section className="stats-section">
            <h2>Comments per Month</h2>

            {Object.entries(activity.comments).map(([month, count]) => (
              <p key={month} className="stats-line">
                <strong>{month}</strong>: {count} comments
              </p>
            ))}
          </section>
        </main>
      </div>
    </div>
  );
}
