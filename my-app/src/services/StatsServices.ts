import api from "../api";

export async function getMyStats() {
  const response = await api.get("/stats/me");
  return response.data;
}

export async function fetchPostPerCategory() {
  return api.get("/stats/posts-per-category").then(res=>res.data);
}

export async function fetchCategory(){
  return api.get("/stats/activity").then(res=> res.data);
}
