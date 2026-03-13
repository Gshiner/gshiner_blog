import request from '@/utils/request'
import type { Tag, ApiResponse } from '@/types'

export const tagApi = {
  getTags(): Promise<ApiResponse<Tag[]>> {
    return request.get('/tags')
  },

  createTag(data: Partial<Tag>): Promise<ApiResponse<Tag>> {
    return request.post('/tags', data)
  },

  deleteTag(id: number): Promise<ApiResponse<void>> {
    return request.delete(`/tags/${id}`)
  }
}
