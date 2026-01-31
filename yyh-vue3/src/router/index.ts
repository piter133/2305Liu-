/*
 * @Author: yingzi
 * @Date: 2025-06-02 15:54:24
 * @LastEditors: yingzi
 * @LastEditTime: 2025-08-23 16:24:53
 * @Description: 请填写简介
 */
import { createRouter, createWebHistory } from 'vue-router';

import Login from '@/views/Login.vue';
import Home from '@/views/Home.vue';


//
// import Dashboard from '@/views/Dashboard.vue';
import Advertisement from '@/views/advertisement/Advertisement.vue';
import AddAdvertisement from '@/views/advertisement/AddAdvertisement.vue';
import EditAdvertisement from '@/views/advertisement/EditAdvertisement.vue';

import User from '@/views/user/index.vue';

import SetRadius from '@/views/jurisdiction/setRadius.vue';
import Jurisdction from '@/views/jurisdiction/index.vue';
import Volunteer from '@/views/volunteer/Volunteer.vue';
import AddVolunteer from '@/views/volunteer/AddVolunteer.vue';
import NotAllowedVolunteerEdit from '@/views/volunteer/NotAllowedVolunteerEdit.vue';
import EditVolunteer from '@/views/volunteer/EditVolunteer.vue';
import Order from '@/views/order/Order.vue';
import OrderDetail from '@/views/order/orderDetail.vue';
import OrderFollowUp from '@/views/order/FollowUp.vue';

import FileManage from '@/views/fileManage/FileManage.vue';
import AddFileManage from '@/views/fileManage/AddFileManage.vue';
import EditFileManage from '@/views/fileManage/EditFileManage.vue';
const routes = [
    {
        path: '/',
        name: 'login',
        component: Login
    },
    {
        path: '/home',
        name: 'home',
        component: Home,
        meta: { requiresAuth: true }, // 添加requiresAuth元信息，表示需要登录才可以跳转
        children: [

             {
                path: '/advertisement',
                name: 'advertisement',
                component: Advertisement
            },
             {
                path: '/basicManagement/advertisement/add',
                name: 'AddAdvertisement',
                component: AddAdvertisement
            },
             {
                path: '/basicManagement/advertisement/edit',
                name: 'EditAdvertisement',
                component: EditAdvertisement
            },
            {
                path: '/user',
                name: 'user',
                component: User
            },
            {
                path: '/jurisdiction/setRadius',
                component: SetRadius,
                name: 'setRadius',
                hidden:true,
                meta: { title: '辖区范围' }
              },
            {
                path:'/jurisdiction',
                component: Jurisdction,
                name:'jurisdiction',
                hidden:false,
                meta:{title:'辖区管理'}
            },
             {
                path: '/volunteer',
                name: 'volunteer',
                component: Volunteer
            },
            {
                path: '/volunteer/addVolunteer',
                name: 'addVolunteer',
                component: AddVolunteer
            },
            {
                path: '/volunteer/detail',
                name: 'detailVolunteerEdit',
                component: NotAllowedVolunteerEdit
            },
             {
                path: '/volunteer/edit',
                name: 'EditVolunteer',
                component: EditVolunteer
            },
            {
                path: '/order',
                name: 'Order',
                component: Order
            },
            {
                path: '/order/orderDetail',
                name: 'OrderDetail',
                component: OrderDetail
            },
            {
                path: '/order/followUp',
                name: 'OrderFollowUp',
                component: OrderFollowUp
            },
            {
                path: '/fileManage',
                name: 'fileManage',
                component: FileManage
            },
             {
                path: '/fileManage/AddFileManage',
                name: 'AddFileManage',
                component: AddFileManage
            },
             {
                path: '/fileManage/EditFileManage',
                name: 'EditFileManage',
                component: EditFileManage
            },


        ]
    }
];
const router = createRouter({
    history: createWebHistory(),
    routes
});
// 添加路由守卫
router.beforeEach((to, from, next) => {
    const requiresAuth = to.matched.some((route) => route.meta.requiresAuth);
    const isUserLoggedIn = sessionStorage.getItem('user');// 获取登录状态的代码，可以从LocalStorage中获取
    if (requiresAuth && !isUserLoggedIn) {
        // 需要登录且用户未登录，跳转到登录页面
        next({ name: 'login' }); // 假设登录页面的路由名称为'login'
    } else {
        // 其他情况，放行
        next();
    }
});
export default router;