export interface User {
  id: number
  username: string
  email: string
  avatar?: string
  createTime?: string
}

export interface Article {
  id: number
  title: string
  summary: string
  content: string
  coverImage?: string
  authorId: number
  authorName?: string
  categoryId?: number
  categoryName?: string
  viewCount: number
  status: number
  createTime: string
  updateTime?: string
  tags?: Tag[]
}

export interface Category {
  id: number
  name: string
  description?: string
  createTime?: string
}

export interface Tag {
  id: number
  name: string
  createTime?: string
}

export interface ArticleRequest {
  title: string
  summary: string
  content: string
  coverImage?: string
  categoryId?: number
  tagIds?: number[]
  status: number
}

export interface LoginRequest {
  username: string
  password: string
}

export interface RegisterRequest {
  username: string
  password: string
  email: string
}

export interface ApiResponse<T> {
  code: number
  message: string
  data: T
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}
