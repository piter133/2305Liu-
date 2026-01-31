import { createStore } from 'vuex'
const store = createStore({

  //状态
    state() {
        return {
            user:sessionStorage.getItem('user'), // 用户信息
        }
    },
    //getter
    getters: {
        // 获取当前用户名信息
        getUsername: (state) => {
            // if (state.user.type == 1) {
            //     return '金牌会员：' + state.user.username;
            // } else if (state.user.type == 2) {
            //     return '银牌会员：' + state.user.username;
            // } else {
                // return '普通会员：'
            // }
            return "超级管理员："+ state.user.username;
        },
        // 获取当前用户
        getCurrentUser:(state) => {
            return state.user;

        }
    },
    mutations: {
        //登录
        login(state, user) {
            state.user = user;
            sessionStorage.setItem('user', user);//保存用户信息
        },
        //注销
        logout(state) {
            state.user = null;
            sessionStorage.removeItem('user');//删除用户信息
        },
    }
});
export default store;