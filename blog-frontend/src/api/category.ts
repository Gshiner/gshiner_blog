import request from '@/utils/request'
import type { Category, ApiResponse } from '@/types'

export const categoryApi = {
  getCategories(): Promise<ApiResponse<Category[]>> {
    return request.get('/categories')
  },

  createCategory(data: Partial<Category>): Promise<ApiResponse<Category>> {
    return request.post('/categories', data)
  },

  updateCategory(id: number, data: Partial<Category>): Promise<ApiResponse<Category>> {
    return request.put(`/categories/${id}`, data)
  },

  deleteCategory(id: number): Promise<ApiResponse<void>> {
    return request.delete(`/categories/${id}`)
  }
}
