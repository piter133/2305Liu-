<template>
   <div class="app-container">
      <div class="search-box">
         <el-form
          class="search-form"
          ref="searchForm"
          :model="queryParams"
          label-width="80px"
        >
          <el-row :gutter="20">       
            <el-col :span="6">
              <el-form-item
                label="手机号码"
                prop="mobile"
                maxlength="50"
              >
              <el-input
                  v-model="queryParams.mobile"
                  placeholder="请输入"
                />
              </el-form-item>
            </el-col>
            <el-col :span="18">
              <div class="btn-col">
                <el-button class="search-btn" @click="search">
                  查询
                </el-button>
                <el-button @click="reset" class="reset-btn">
                  重置
                </el-button>
              </div>
            </el-col>
          </el-row>
          </el-form>
      </div>
      <div class="list-box">
         <div class="table-list">
            <el-table
               ref="multipleTableRef"
               :data="tableData"
               class="table-box"
            >
               <el-table-column label="序号" width="80" type="index"/>
               <el-table-column prop="name" label="账号" min-width="120"/>
               <el-table-column prop="mobile" label="手机号" min-width="120"/>
               <el-table-column prop="createTime" label="注册时间" min-width="160"/>
               <el-table-column prop="defaultAddress" label="默认地址" min-width="160"/>
               <template #empty>
                  <img src="../../assets/images/empty.png" alt="" style="width:160px">       
               </template>
            </el-table>
            <pagination
              class="pagination"
              v-show="total > 0"
              :total="total"
              v-model:page="queryParams.page"
              v-model:limit="queryParams.limit"
              @pagination="getList"
            />
         </div>
      </div>
     
   </div>
</template>

<script setup name="User">
import { listUser } from "@/api/basicManagement/user";
import { ref,reactive,onMounted } from "vue";
// 表格相关属性
const multipleTableRef=ref(null)
const tableData=ref([])
const total=ref(0)
const queryParams = reactive({
   page: 1,
   limit: 10,
   mobile:''
})

onMounted(() => {
   getList(); // 获取列表数据
})

// 获取列表数据
const getList = () => {
   listUser(queryParams).then(res => {
      total.value = res.data.total;
      tableData.value = res.data.records;
   });
};

// 查询
const search = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   getList();
};

// 重置
const reset = () => {
   queryParams.page = 1;
   queryParams.limit = 10;
   queryParams.mobile = '';
   getList();
};
</script>

<style lang="scss" scoped>
.app-container{
  height: 100%;
   .search-box{
      width: 100%;
      height: 72px;
      border-radius: 8px;
      background: #FFFFFF;
      margin-bottom: 20px;
      padding: 20px;
      padding-left: 0px;
      .btn-col{
         float: right;
      }
      .search-btn{
         background: #04849E;
         box-sizing: border-box;
         border: 1px solid #04849E;
         color: #FFFFFF;
         margin-right: 10px;
      }
      .reset-btn{
         background: #FFFFFF;
         box-sizing: border-box;
         border: 1px solid #666666;
         color: #666666;
         font-size: 14px;
         &:hover{
            background: rgba(4, 132, 158, 0.1);
            border: 1px solid #04849E;
            color: #04849E;
         }
      }
   }
   .list-box{
      width: 100%;
      height: calc(100% - 92px);
      border-radius: 8px;
      padding: 20px;
      background: #FFFFFF;
   }
}
.search-form{
   width: 100%;
}
.neu-button-export {
   width: 10px;
   height:10px;
   background: url('../../assets/images/export-icon.png') no-repeat;
   background-size: 100% 100%; 
   margin-right: 8px;
}
.table-list{
   position: relative;
   .table-box{
      width: 100%;
      max-height: calc(100vh - 350px);
      overflow-x: hidden;
      overflow-y: auto;
   }
   .pagination{
      margin-right: 50px;
   }
}
</style>
