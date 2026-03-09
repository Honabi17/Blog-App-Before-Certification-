import type { StatCardProps } from "../types/StatCard";

export default function StatCard({ label, value }: StatCardProps) {
  return (
    <div
      style={{
        padding: "20px",
        borderRadius: "10px",
        background: "#f5f5f5",
        textAlign: "center",
      }}
    >
      <h2>{value}</h2>
      <p>{label}</p>
    </div>
  );
}
