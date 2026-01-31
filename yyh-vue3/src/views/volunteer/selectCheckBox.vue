<template>
  <el-select
    v-model="menusTitle"
    multiple
    :placeholder="props.placeholder"
    clearable
    collapse-tags
    collapse-tags-tooltip
    @clear="clearData"
    @remove-tag="removeTag"
  >
    <el-checkbox v-model="checkedAll" @change="selectAll">全选</el-checkbox>
    <el-option
      v-for="(item, index) in menuList"
      :key="item[props.id]"
      :value="item[props.id]"
      :disabled="true"
    >
      <el-checkbox
        :disabled="item.disabled"
        :label="item[props.label]"
        size="large"
        @change="changeCheckBox(item, index)"
        :checked="isChecked(item, index)"
        v-model="checkBoxObj[index]"
      />
    </el-option>
  </el-select>

</template>
<script  setup>
import { ref, reactive, defineProps, defineEmits, onMounted } from "vue";
const props = defineProps({
  list: { type: Array, required: true },
  id: { type: String, required: true },
  label: { type: String, required: true },
  modelValue: { type: Array },
  placeholder: { type: String, default: "选择" }
});
const emit = defineEmits(["update:modelValue"]);
const value = ref("");
const checkedAll = ref("false");
// 被选中的值
const menus = ref([]);
// 传过来的值（下拉框选项）
const menuList = props.list;
const checkBoxObj = ref({});
menuList.forEach((res, index) => {
  checkBoxObj.value[index] = false;
});
// tag标签
const menusTitle = ref([]);
const selectAll = (value) => {
  menus.value = [];
  menusTitle.value = [];
  if (value) {
    menuList.forEach((item, index) => {
      // 如果没被禁用
      if(!item.disabled){
        // 被选中得
        menus.value.push(item[props.id]);
        // tag
        menusTitle.value.push(item[props.label]);
        // 复选框状态
        checkBoxObj.value[index] = true;
      }   
    });
  } else {
    menus.value = [];
    menusTitle.value = [];
    menuList.forEach((item, index) => {
      checkBoxObj.value[index] = false;
    });
  }
  emit("update:modelValue", menus.value);
};
const isChecked = (item) => {
  return menus.value.indexOf(item[props.id]) > -1;
};
// 改变勾选项
const changeCheckBox = (item, index) => {
  let i = menus.value.indexOf(item[props.id]);
  if (i == -1) {
    menus.value.push(item[props.id]);
    menusTitle.value.push(item[props.label]);
  } else {
    menus.value.splice(i, 1);
    menusTitle.value.splice(i, 1);
  }
  if (menus.value.length == menuList.length) {
    checkedAll.value = true;
  } else {
    checkedAll.value = false;
  }
  emit("update:modelValue", menus.value);
};
// 清空tag
const clearData = () => {
  menus.value = [];
  menusTitle.value = [];
  emit("update:modelValue", menus.value);
  checkedAll.value = false;
  menuList.forEach((item, index) => {
    checkBoxObj.value[index] = false;
  });
};
// 移除tag
const removeTag=(val)=>{
  let i
  let removeIndex
  menuList.forEach((item,index)=>{
    if(item.label==val){
      i=index
    }
  })
  menusTitle.value.forEach((item,index)=>{
    if(item==val){
      removeIndex=index
    }
  })
  menus.value.splice(removeIndex, 1); 
  checkBoxObj.value[i] = false;
  console.log('menus.value',menus.value)
  if (menus.value.length == menuList.length) {
    checkedAll.value = true;
  } else {
    checkedAll.value = false;
  }
  emit("update:modelValue", menus.value);
}
</script>
<style lang="scss" scoped>
.el-select-dropdown {
  .el-checkbox {
    display: flex;
    align-items: center;
    padding-left: 20px;
    width: 100%;
    box-sizing: border-box;
  }
  .el-select-dropdown__item {
    padding: 0;
    display: flex;
    align-items: center;
  }
}
:deep(.el-checkbox__input.is-checked .el-checkbox__inner){
  background-color: #04849E;
  border-color: #04849E;
}
.el-select-dropdown .el-select-dropdown__item.is-disabled:hover{
  background-color: #EEFDFF;
}
:deep(.el-checkbox__input.is-checked+.el-checkbox__label){
  color: #666666;
}
:deep(.el-select__tags .el-tag){
  background-color: #EEFDFF;
  color: #666666;
  min-width: 0px !important;
}
:deep(.el-tag .el-tag__close) {
    color: #666;
}
</style>
