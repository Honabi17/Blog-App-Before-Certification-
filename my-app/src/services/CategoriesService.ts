import api from "../api";
import type { Category } from "../types/Category";

export async function fetchCategoriesServices() {
  const { data } = await api.get("/categories");
  return data;
}

export async function fetchCategoryByIdService(id: number) {
  const { data } = await api.get<Category>(`/categories/${id}`);
  return data;
}

export async function updateCategoryService(id: number, name: string) {
  const { data } = await api.put(`/categories/${id}`, { name });
  return data;
}

export async function createCategoryService(name: string) {
  const { data } = await api.post("/categories", { name });
  return data;
}

export async function deleteCategoryService(id: number) {
  const { data } = await api.delete(`/categories/${id}`);
  return data;
}

export async function giveCategoryPermissionService(categoryId: number, username: string) {
  const userResponse = await api.get(`/users/username/${username}`); 
  const userId = userResponse.data.id;
  
  const { data } = await api.put(`/users/${userId}/permissions`, { 
    categoryIds: [categoryId] 
  });
  return data; 
}
