import { useEffect, useState } from "react";
import Sidebar from "../../components/layout/Sidebar";
import Header from "../../components/layout/Header";
import StatCard from "../../css/StatCard";
import { getMyStats } from "../../services/StatsServices";
import type { MyStats } from "../../types/MyStats";
import "../../css/Me.css";

export default function MyStats() {
  const [stats, setStats] = useState<MyStats | null>(null);

  useEffect(() => {
    async function loadStats() {
      const data = await getMyStats();
      setStats(data);
    }
    loadStats();
  }, []);

  if (!stats) {
    return <p>Loading...</p>;
  }

  return (
    <div className="mystats-layout">
      <Sidebar />

      <div className="mystats-content">
        <Header />

        <main className="mystats-main">
          <h1 className="mystats-title">My Statistics</h1>
          <p className="mystats-subtitle">Your personal activity overview</p>

          <div className="mystats-grid">
            <StatCard label="Posts Created" value={stats.postsCreated} />
            <StatCard
              label="Categories Created"
              value={stats.categoriesCreated}
            />
            <StatCard label="Comments Made" value={stats.commentsMade} />
            <StatCard label="Posts You Can Edit" value={stats.postsAllowed} />
            <StatCard
              label="Categories You Can Edit"
              value={stats.categoriesAllowed}
            />
          </div>
        </main>
      </div>
    </div>
  );
}
