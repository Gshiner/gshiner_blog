import request from '@/utils/request'
import type { LoginRequest, RegisterRequest, ApiResponse, User } from '@/types'

export const authApi = {
  login(data: LoginRequest): Promise<ApiResponse<{ token: string; user: User }>> {
    return request.post('/auth/login', data)
  },

  register(data: RegisterRequest): Promise<ApiResponse<{ token: string; user: User }>> {
    return request.post('/auth/register', data)
  }
}
