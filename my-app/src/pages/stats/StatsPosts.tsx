import { useEffect, useState } from "react";
import { fetchPostPerCategory } from "../../services/StatsServices";

import "../../css/StatsPosts.css";

export default function StatsPosts() {
  const [data, setData] = useState<Record<string, number> | null>(null);

  useEffect(() => {
    async function load() {
      const result = await fetchPostPerCategory();
      setData(result);
    }
    load();
  }, []);

  if (!data) {
    return <p>Loading...</p>;
  }

  return (
    <div className="stats-posts-layout">
      <div className="stats-posts-content">
        <main className="stats-posts-main">
          <h1 className="stats-posts-title">Posts per Category</h1>
          <p className="stats-posts-subtitle">
            Overview of how many posts each category contains
          </p>

          <div className="stats-posts-list">
            {Object.keys(data).length > 0 ? (
              Object.entries(data).map(([category, count]) => (
                <div key={category} className="stats-posts-item">
                  <strong>{category}</strong>: {count} posts
                </div>
              ))
            ) : (
              <p>No categories found</p>
            )}
          </div>
        </main>
      </div>
    </div>
  );
}
