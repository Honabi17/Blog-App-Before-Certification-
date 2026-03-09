import api from "../api";

export async function createPostService(data: any) {
  const response = await api.post("/posts", data);
  return response.data;
}

export async function updatePostService(id: number, data: any) {
  const response = await api.put(`/posts/${id}`, data);
  return response.data;
}

export async function fetchPostService(id: number) {
  const response = await api.get(`/posts/${id}`);
  return response.data;
}

export async function fetchPostsService() {
  const response = await api.get("/posts");
  return response.data;
}

export async function searchPostService(query: string){
  const response = await api.get(`/posts/search?query=${query}`);
  return response.data;
}

export async function deletePostService(id:number){
  const response = await api.delete(`/posts/${id}`);
  return response.data;
}