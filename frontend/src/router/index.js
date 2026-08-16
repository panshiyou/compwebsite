import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  // 前台
  { path: '/', name: 'Home', component: () => import('../views/front/Home.vue') },
  { path: '/about', name: 'About', component: () => import('../views/front/About.vue') },
  { path: '/product', name: 'ProductList', component: () => import('../views/front/ProductList.vue') },
  { path: '/product/:id', name: 'ProductDetail', component: () => import('../views/front/ProductDetail.vue') },
  { path: '/case', name: 'CaseList', component: () => import('../views/front/CaseList.vue') },
  { path: '/case/:id', name: 'CaseDetail', component: () => import('../views/front/CaseDetail.vue') },
  { path: '/news', name: 'NewsList', component: () => import('../views/front/NewsList.vue') },
  { path: '/news/:id', name: 'NewsDetail', component: () => import('../views/front/NewsDetail.vue') },
  { path: '/team', name: 'Team', component: () => import('../views/front/Team.vue') },
  { path: '/contact', name: 'Contact', component: () => import('../views/front/Contact.vue') },

  // 后台
  { path: '/admin/login', name: 'AdminLogin', component: () => import('../views/admin/Login.vue') },
  {
    path: '/admin',
    component: () => import('../views/admin/Layout.vue'),
    meta: { requiresAuth: true },
    children: [
      { path: '', name: 'Dashboard', component: () => import('../views/admin/Dashboard.vue') },
      { path: 'banner', name: 'BannerManage', component: () => import('../views/admin/BannerManage.vue') },
      { path: 'category', name: 'CategoryManage', component: () => import('../views/admin/CategoryManage.vue') },
      { path: 'article', name: 'ArticleManage', component: () => import('../views/admin/ArticleManage.vue') },
      { path: 'article/edit/:id?', name: 'ArticleEdit', component: () => import('../views/admin/ArticleEdit.vue') },
      { path: 'product', name: 'ProductManage', component: () => import('../views/admin/ProductManage.vue') },
      { path: 'product/edit/:id?', name: 'ProductEdit', component: () => import('../views/admin/ProductEdit.vue') },
      { path: 'case', name: 'CaseManage', component: () => import('../views/admin/CaseManage.vue') },
      { path: 'case/edit/:id?', name: 'CaseEdit', component: () => import('../views/admin/CaseEdit.vue') },
      { path: 'team', name: 'TeamManage', component: () => import('../views/admin/TeamManage.vue') },
      { path: 'config', name: 'ConfigManage', component: () => import('../views/admin/ConfigManage.vue') },
      { path: 'message', name: 'MessageManage', component: () => import('../views/admin/MessageManage.vue') },
      { path: 'file', name: 'FileManage', component: () => import('../views/admin/FileManage.vue') },
      { path: 'admins', name: 'AdminManage', component: () => import('../views/admin/AdminManage.vue') },
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('admin_token')
    if (!token) {
      return next('/admin/login')
    }
  }
  next()
})

export default router
