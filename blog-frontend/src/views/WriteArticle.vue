<template>
  <div class="write-article">
    <el-card>
      <template #header>
        <div class="card-header">
          <h2>{{ isEdit ? '编辑文章' : '写文章' }}</h2>
        </div>
      </template>
      
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入文章标题" />
        </el-form-item>
        
        <el-form-item label="分类">
          <el-select v-model="form.categoryId" placeholder="选择分类" clearable>
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="标签">
          <el-select
            v-model="form.tagIds"
            multiple
            placeholder="选择标签"
            clearable
          >
            <el-option
              v-for="tag in tags"
              :key="tag.id"
              :label="tag.name"
              :value="tag.id"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="摘要">
          <el-input
            v-model="form.summary"
            type="textarea"
            :rows="3"
            placeholder="请输入文章摘要"
          />
        </el-form-item>
        
        <el-form-item label="内容" prop="content">
          <div class="editor-container">
            <div class="editor-tabs">
              <el-radio-group v-model="editorMode">
                <el-radio-button label="edit">编辑</el-radio-button>
                <el-radio-button label="preview">预览</el-radio-button>
                <el-radio-button label="split">分屏</el-radio-button>
              </el-radio-group>
            </div>
            
            <div class="editor-content" :class="editorMode">
              <div class="editor-input" v-show="editorMode !== 'preview'">
                <el-input
                  v-model="form.content"
                  type="textarea"
                  :rows="20"
                  placeholder="使用 Markdown 格式编写文章内容..."
                />
              </div>
              
              <div class="editor-preview" v-show="editorMode !== 'edit'">
                <div class="preview-content" v-html="renderedContent"></div>
              </div>
            </div>
          </div>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="submitForm(0)">保存草稿</el-button>
          <el-button type="success" @click="submitForm(1)">发布文章</el-button>
          <el-button @click="goBack">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { marked } from 'marked'
import DOMPurify from 'dompurify'
import { ElMessage } from 'element-plus'
import { articleApi } from '@/api/article.js'
import { categoryApi } from '@/api/category.js'
import { tagApi } from '@/api/tag.js'
import type { ArticleRequest, Category, Tag } from '@/types'
import type { FormInstance, FormRules } from 'element-plus'

const route = useRoute()
const router = useRouter()

const isEdit = computed(() => !!route.params.id)
const articleId = computed(() => Number(route.params.id))

const formRef = ref<FormInstance>()
const editorMode = ref('edit')

const form = reactive<ArticleRequest>({
  title: '',
  summary: '',
  content: '',
  coverImage: '',
  categoryId: undefined,
  tagIds: [],
  status: 0
})

const categories = ref<Category[]>([])
const tags = ref<Tag[]>([])

const rules: FormRules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const renderedContent = computed(() => {
  if (!form.content) return ''
  const html = marked.parse(form.content) as string
  return DOMPurify.sanitize(html)
})

const fetchCategories = async () => {
  try {
    const res = await categoryApi.getCategories()
    categories.value = res.data || []
  } catch (error) {
    console.error('Failed to fetch categories:', error)
  }
}

const fetchTags = async () => {
  try {
    const res = await tagApi.getTags()
    tags.value = res.data || []
  } catch (error) {
    console.error('Failed to fetch tags:', error)
  }
}

const fetchArticle = async () => {
  if (!isEdit.value) return
  
  try {
    const res = await articleApi.getArticleById(articleId.value)
    const article = res.data
    Object.assign(form, {
      title: article.title,
      summary: article.summary,
      content: article.content,
      coverImage: article.coverImage,
      categoryId: article.categoryId,
      tagIds: article.tags?.map((t: Tag) => t.id) || [],
      status: article.status
    })
  } catch (error) {
    console.error('Failed to fetch article:', error)
    ElMessage.error('获取文章失败')
  }
}

const submitForm = async (status: number) => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        form.status = status
        
        if (isEdit.value) {
          await articleApi.updateArticle(articleId.value, form)
          ElMessage.success('文章更新成功')
        } else {
          await articleApi.createArticle(form)
          ElMessage.success('文章发布成功')
        }
        
        router.push('/')
      } catch (error) {
        console.error('Failed to save article:', error)
        ElMessage.error('保存失败')
      }
    }
  })
}

const goBack = () => {
  router.back()
}

onMounted(() => {
  fetchCategories()
  fetchTags()
  fetchArticle()
})
</script>

<style scoped>
.write-article {
  max-width: 1200px;
  margin: 0 auto;
}

.card-header h2 {
  margin: 0;
}

.editor-container {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.editor-tabs {
  padding: 10px;
  border-bottom: 1px solid #dcdfe6;
  background: #f5f7fa;
}

.editor-content {
  display: flex;
  min-height: 400px;
}

.editor-content.edit .editor-input {
  width: 100%;
}

.editor-content.preview .editor-preview {
  width: 100%;
}

.editor-content.split .editor-input,
.editor-content.split .editor-preview {
  width: 50%;
}

.editor-input {
  border-right: 1px solid #dcdfe6;
}

.editor-input :deep(.el-textarea__inner) {
  border: none;
  border-radius: 0;
  font-family: monospace;
  resize: none;
}

.editor-preview {
  padding: 20px;
  background: #fff;
  overflow-y: auto;
}

.preview-content {
  line-height: 1.8;
}

.preview-content :deep(h1),
.preview-content :deep(h2),
.preview-content :deep(h3),
.preview-content :deep(h4),
.preview-content :deep(h5),
.preview-content :deep(h6) {
  margin: 20px 0 12px;
}

.preview-content :deep(p) {
  margin: 12px 0;
}

.preview-content :deep(code) {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 3px;
}

.preview-content :deep(pre) {
  background: #f5f5f5;
  padding: 16px;
  border-radius: 8px;
  overflow-x: auto;
}

.preview-content :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 16px;
  margin: 12px 0;
  color: #666;
}
</style>
