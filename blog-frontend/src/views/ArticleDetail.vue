<template>
  <div class="article-detail" v-if="article">
    <el-card>
      <div class="article-header">
        <h1>{{ article.title }}</h1>
        <div class="article-meta">
          <span><el-icon><User /></el-icon> {{ article.authorName }}</span>
          <span><el-icon><Calendar /></el-icon> {{ formatDate(article.createTime) }}</span>
          <span><el-icon><View /></el-icon> {{ article.viewCount }} 阅读</span>
          <el-tag v-if="article.categoryName">{{ article.categoryName }}</el-tag>
        </div>
        <div class="article-tags" v-if="article.tags && article.tags.length > 0">
          <el-tag v-for="tag in article.tags" :key="tag.id" type="info" size="small">
            {{ tag.name }}
          </el-tag>
        </div>
      </div>
      
      <el-divider />
      
      <div class="article-content" v-html="renderedContent"></div>
      
      <el-divider />
      
      <div class="article-actions">
        <el-button @click="goBack">
          <el-icon><ArrowLeft /></el-icon>
          返回列表
        </el-button>
        <el-button type="primary" @click="editArticle" v-if="userStore.isLoggedIn">
          <el-icon><Edit /></el-icon>
          编辑
        </el-button>
      </div>
    </el-card>
  </div>
  
  <el-skeleton v-else :rows="10" animated />
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { marked } from 'marked'
import DOMPurify from 'dompurify'
import { articleApi } from '@/api/article.js'
import { useUserStore } from '@/stores/user'
import type { Article } from '@/types'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const article = ref<Article | null>(null)
const loading = ref(false)

const renderedContent = computed(() => {
  if (!article.value?.content) return ''
  const html = marked.parse(article.value.content) as string
  return DOMPurify.sanitize(html)
})

const fetchArticle = async () => {
  const id = Number(route.params.id)
  if (!id) return
  
  loading.value = true
  try {
    const res = await articleApi.getArticleById(id)
    article.value = res.data
  } catch (error) {
    console.error('Failed to fetch article:', error)
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.push('/')
}

const editArticle = () => {
  if (article.value) {
    router.push(`/edit/${article.value.id}`)
  }
}

const formatDate = (date: string) => {
  return new Date(date).toLocaleString('zh-CN')
}

onMounted(() => {
  fetchArticle()
})
</script>

<style scoped>
.article-detail {
  max-width: 900px;
  margin: 0 auto;
}

.article-header {
  text-align: center;
  padding: 20px 0;
}

.article-header h1 {
  font-size: 32px;
  margin-bottom: 20px;
  color: #333;
}

.article-meta {
  display: flex;
  justify-content: center;
  gap: 20px;
  color: #666;
  font-size: 14px;
  margin-bottom: 16px;
}

.article-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.article-tags {
  display: flex;
  justify-content: center;
  gap: 8px;
}

.article-content {
  padding: 20px 0;
  line-height: 1.8;
  font-size: 16px;
  color: #333;
}

.article-content :deep(h1),
.article-content :deep(h2),
.article-content :deep(h3),
.article-content :deep(h4),
.article-content :deep(h5),
.article-content :deep(h6) {
  margin: 24px 0 16px;
  color: #333;
}

.article-content :deep(p) {
  margin: 16px 0;
}

.article-content :deep(code) {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 3px;
  font-family: monospace;
}

.article-content :deep(pre) {
  background: #f5f5f5;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
}

.article-content :deep(pre code) {
  background: none;
  padding: 0;
}

.article-content :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 16px;
  margin: 16px 0;
  color: #666;
}

.article-content :deep(ul),
.article-content :deep(ol) {
  margin: 16px 0;
  padding-left: 24px;
}

.article-content :deep(img) {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
}

.article-actions {
  display: flex;
  gap: 12px;
  justify-content: center;
  padding: 20px 0;
}
</style>
