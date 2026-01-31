<template>
  <div class="content">
    <div id="map">
    </div>
    <div class="footer">
      <div>设置范围半径：<span>{{baiduValue.radius}}</span>米</div>
      <div>
        <el-button type="primary" class="save-btn" @click="setMapJurisdiction" :loading="loading">保存设置</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { getJurisdiction, setJurisdiction } from "@/api/basicManagement/jurisdiction";
import { onMounted, getCurrentInstance, reactive, ref } from "vue";
const { proxy } = getCurrentInstance();
const loading = ref(false)
const baiduValue = reactive({
  longitude: null, // 经度
  latitude: null, // 纬度
  radius: null // 半径
})

// 获取辖区服务范围
const getMapJurisdiction = () => {
  getJurisdiction({ communityId: '1' }).then(res => {
    if (res.code == 200) {
      mapCircle(res.data.longitude, res.data.latitude, res.data.rangeRadius);
    } else {
      getCity();
    }
  })
}

// 获取当前位置经纬度
const getCity = () => {
  const getLocation = new BMapGL.Geolocation();
  getLocation.getCurrentPosition((position) => {
    // position中存放所有的定位数据
    // 这里获取的是经度和纬度
    baiduValue.longitude = position.longitude;
    baiduValue.latitude = position.latitude;
    mapCircle(baiduValue.longitude, baiduValue.latitude, 1000)
  }, () => {
    proxy.$modal.msgWarning("定位失败!'");
  }, {provider: 'baidu'});
}

// 地图显示及设定半径范围
const mapCircle = (longitude, latitude, radius) => {
  const map = new BMapGL.Map('map');
  const point = new BMapGL.Point(longitude, latitude);
  map.centerAndZoom(point, 15);
  map.enableScrollWheelZoom(true);
  // 绘制圆
  const circle = new BMapGL.Circle(point, radius, {
      strokeColor: '#04849E',
      strokeWeight: 2,
      strokeOpacity: 0.5
  });
  map.addOverlay(circle);
  circle.enableEditing();
  //鼠标点击或拖动显示半径
  var clickEvts = ['click','lineupdate'];
  for (let i = 0; i < clickEvts.length; i++)  {
    const event = clickEvts[i];
    circle.addEventListener(event,function(e){
      switch (event) {
        case 'click':
          baiduValue.radius = circle.radius.toFixed(0)
          break;
        case 'lineupdate':
          baiduValue.radius = circle.radius.toFixed(0)
          break;
      }
    })
  }
}

// 设置辖区范围
const setMapJurisdiction = () => {
  loading.value = true
  let param = {
    "id": 1, //社区id（默认1）
    "longitude": baiduValue.longitude, //社区范围经度
    "latitude": baiduValue.latitude, //社区范围纬度
    "rangeRadius": baiduValue.radius //社区范围半径
  }
  setJurisdiction(param).then(res => {
    if (res.code == 200) {
      proxy.$modal.msgSuccess("设置成功");
    } else {
      proxy.$modal.msgWarning("设置失败");
    }
    loading.value = false
  }).catch(() => {
    loading.value = false;
  });
}

onMounted(()=>{
  getMapJurisdiction()
})
</script>

<style lang='scss' scoped>
.content {
  width: 100vw;
  height: 100vh;
  #map{
    width: 100%;
    height: 100%;
    z-index: 99;
  }
  .footer{
    position: fixed;
    background: #fff;
    z-index: 999;
    top: 100px;
    right: 100px;
    padding: 30px;
    .save-btn{
      width: 100%;
      margin-top: 20px;
      background: #04849E;
      box-sizing: border-box;
      border: 1px solid #04849E;
      color: #FFFFFF;
    }
  }
}
</style>
