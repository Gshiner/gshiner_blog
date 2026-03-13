<template>
  <div class="home">
    <div class="hero">
      <h1>欢迎来到 GShiner Blog</h1>
      <p>分享技术、记录生活</p>
    </div>
    
    <div class="article-list">
      <h2>最新文章</h2>
      <el-row :gutter="20">
        <el-col :span="24" v-for="article in articles" :key="article.id">
          <el-card class="article-card" shadow="hover" @click="goToArticle(article.id)">
            <div class="article-header">
              <h3>{{ article.title }}</h3>
              <div class="article-meta">
                <span><el-icon><User /></el-icon> {{ article.authorName }}</span>
                <span><el-icon><Calendar /></el-icon> {{ formatDate(article.createTime) }}</span>
                <span><el-icon><View /></el-icon> {{ article.viewCount }}</span>
                <el-tag v-if="article.categoryName" size="small">{{ article.categoryName }}</el-tag>
              </div>
            </div>
            <p class="article-summary">{{ article.summary }}</p>
            <div class="article-tags" v-if="article.tags && article.tags.length > 0">
              <el-tag v-for="tag in article.tags" :key="tag.id" size="small" type="info">
                {{ tag.name }}
              </el-tag>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <el-empty v-if="articles.length === 0" description="暂无文章" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { articleApi } from '@/api/article.js'
import type { Article } from '@/types'

const router = useRouter()
const articles = ref<Article[]>([])
const loading = ref(false)

const fetchArticles = async () => {
  loading.value = true
  try {
    const res = await articleApi.getPublishedArticles()
    articles.value = res.data || []
  } catch (error) {
    console.error('Failed to fetch articles:', error)
  } finally {
    loading.value = false
  }
}

const goToArticle = (id: number) => {
  router.push(`/article/${id}`)
}

const formatDate = (date: string) => {
  return new Date(date).toLocaleDateString('zh-CN')
}

onMounted(() => {
  fetchArticles()
})
</script>

<style scoped>
.home {
  padding: 20px 0;
}

.hero {
  text-align: center;
  padding: 60px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 12px;
  margin-bottom: 40px;
}

.hero h1 {
  font-size: 36px;
  margin-bottom: 16px;
}

.hero p {
  font-size: 18px;
  opacity: 0.9;
}

.article-list h2 {
  margin-bottom: 20px;
  color: #333;
}

.article-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: transform 0.3s;
}

.article-card:hover {
  transform: translateY(-4px);
}

.article-header h3 {
  margin: 0 0 12px 0;
  color: #333;
  font-size: 20px;
}

.article-meta {
  display: flex;
  gap: 16px;
  color: #666;
  font-size: 14px;
  margin-bottom: 12px;
}

.article-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.article-summary {
  color: #666;
  line-height: 1.6;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-tags {
  margin-top: 12px;
  display: flex;
  gap: 8px;
}
</style>
