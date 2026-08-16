<template>
  <div>
    <h3 class="text-xl font-bold mb-6">{{ isEdit ? '编辑文章' : '发布文章' }}</h3>
    <el-form :model="form" label-width="80px" class="max-w-4xl">
      <el-form-item label="标题"><el-input v-model="form.title" placeholder="请输入标题" /></el-form-item>
      <el-form-item label="分类"><el-select v-model="form.categoryId" placeholder="选择分类"><el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" /></el-select></el-form-item>
      <el-form-item label="作者"><el-input v-model="form.author" placeholder="作者" /></el-form-item>
      <el-form-item label="摘要"><el-input v-model="form.summary" type="textarea" :rows="2" placeholder="摘要" /></el-form-item>
      <el-form-item label="封面图">
        <div class="flex gap-2 items-start">
          <el-input v-model="form.cover" placeholder="封面图URL" class="flex-1" />
          <el-upload :show-file-list="false" :http-request="uploadCover" accept="image/*">
            <el-button type="primary" :loading="uploading">上传</el-button>
          </el-upload>
        </div>
        <img v-if="form.cover" :src="form.cover" class="mt-2 h-32 object-cover rounded border" />
      </el-form-item>
      <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item>
      <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio :label="1">发布</el-radio><el-radio :label="0">草稿</el-radio></el-radio-group></el-form-item>
      <el-form-item label="内容">
        <div class="border" style="min-height:400px"><Toolbar :editor="editorRef" :defaultConfig="toolbarConfig" mode="default" /><Editor :defaultConfig="editorConfig" mode="default" v-model="form.content" @onCreated="handleCreated" style="height:400px;overflow-y:hidden" /></div>
      </el-form-item>
      <el-form-item><el-button type="primary" @click="save" :loading="saving">保存</el-button><el-button @click="$router.back()">取消</el-button></el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, onMounted, reactive, shallowRef, computed, onBeforeUnmount } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'
import '@wangeditor/editor/dist/css/style.css'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'

const route = useRoute(); const router = useRouter()
const isEdit = computed(() => !!route.params.id)
const categories = ref([])
const saving = ref(false)
const uploading = ref(false)
const form = reactive({ title: '', categoryId: null, author: '管理员', summary: '', cover: '', content: '', sort: 0, status: 1 })
const editorRef = shallowRef()
const toolbarConfig = { excludeKeys: ['fullScreen'] }
const editorConfig = { placeholder: '请输入内容...', MENU_CONF: {} }

const uploadCover = async ({ file }) => {
  uploading.value = true
  try {
    const fd = new FormData(); fd.append('file', file)
    const res = await request.post('/admin/file/upload', fd, {})
    form.cover = res.data.fileUrl
    ElMessage.success('封面上传成功')
  } finally { uploading.value = false }
}

editorConfig.MENU_CONF['uploadImage'] = {
  async customUpload(file, insertFn) {
    const fd = new FormData(); fd.append('file', file)
    const res = await request.post('/admin/file/upload', fd, {})
    insertFn(res.data.fileUrl)
  }
}

const handleCreated = (editor) => { editorRef.value = editor }

onMounted(async () => {
  const catRes = await request.get('/admin/category/list')
  categories.value = catRes.data || []
  if (isEdit.value) {
    const res = await request.get('/article/' + route.params.id)
    if (res.data) Object.assign(form, res.data)
  }
})

const save = async () => {
  if (!form.title) { ElMessage.warning('请输入标题'); return }
  if (!form.content) { ElMessage.warning('请输入内容'); return }
  saving.value = true
  try {
    const data = { ...form }
    if (isEdit.value) data.id = Number(route.params.id)
    await request.post('/admin/article/save', data)
    ElMessage.success('保存成功')
    router.push('/admin/article')
  } finally { saving.value = false }
}

onBeforeUnmount(() => { if (editorRef.value) editorRef.value.destroy() })
</script>
