import request from '@/utils/request'
import type { Article, ArticleRequest, ApiResponse, PageResult } from '@/types'

export const articleApi = {
  getArticles(page = 1, size = 10): Promise<PageResult<Article>> {
    return request.get(`/articles?page=${page}&size=${size}`)
  },

  getPublishedArticles(): Promise<ApiResponse<Article[]>> {
    return request.get('/articles/published')
  },

  getArticleById(id: number): Promise<ApiResponse<Article>> {
    return request.get(`/articles/${id}`)
  },

  createArticle(data: ArticleRequest): Promise<ApiResponse<Article>> {
    return request.post('/articles', data)
  },

  updateArticle(id: number, data: ArticleRequest): Promise<ApiResponse<Article>> {
    return request.put(`/articles/${id}`, data)
  },

  deleteArticle(id: number): Promise<ApiResponse<void>> {
    return request.delete(`/articles/${id}`)
  }
}
