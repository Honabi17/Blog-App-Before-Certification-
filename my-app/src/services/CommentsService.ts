import api from "../api";

export async function fetchAllCommentsService(){

    const response = await api.get("/comments");
    return response.data;
}

export async function deleteCommentService(id:number){
    return api.delete(`/comments/${id}`);
}


export async function fetchCommentsByPostService(postId: number) {
  const response = await api.get(`/comments/post/${postId}`);
  return response.data;
}

export async function createCommentService(dto: {
  content: string;
  postId: number;
}) {
  const response = await api.post("/comments", dto);
  return response.data;
}

export async function fetchCommentsService() { 
  const response = await api.get("/comments/public"); 
  return response.data; 
}

export async function editCommentService(id:number, dto:{content:string}){
  return api.put(`/comments/${id}`, dto );
}