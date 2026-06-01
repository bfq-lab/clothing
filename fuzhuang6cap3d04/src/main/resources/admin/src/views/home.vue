<template>
	<div class="home-content" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<!-- title -->
		<div id="home-title" class="home-title animate__animated">
			<div class="titles" >
				<span>欢迎使用</span>
				{{this.$project.projectName}}
			</div>
		</div>
		<!-- statis -->
		<div class="statis-box">
			<div id="statis1" class="statis1 animate__animated" v-if="isAuth('yonghu','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang1"></span>
				</div>
				<div class="right">
					<div class="num">{{yonghuCount}}</div>
					<div class="name">用户总数</div>
				</div>
			</div>
			<div id="statis2" class="statis2 animate__animated" v-if="isAuth('shangjia','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang15"></span>
				</div>
				<div class="right">
					<div class="num">{{shangjiaCount}}</div>
					<div class="name">商家总数</div>
				</div>
			</div>
			<div id="statis3" class="statis3 animate__animated" v-if="isAuth('hanfufuzhuang','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang1"></span>
				</div>
				<div class="right">
					<div class="num">{{hanfufuzhuangCount}}</div>
					<div class="name">汉服服装总数</div>
				</div>
			</div>
			<div id="statis4" class="statis4 animate__animated" v-if="isAuth('minzufuzhuang','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang17"></span>
				</div>
				<div class="right">
					<div class="num">{{minzufuzhuangCount}}</div>
					<div class="name">民族服装总数</div>
				</div>
			</div>
			<div id="statis5" class="statis5 animate__animated" v-if="isAuth('fuzhuangzulin','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang1"></span>
				</div>
				<div class="right">
					<div class="num">{{fuzhuangzulinCount}}</div>
					<div class="name">服装租赁总数</div>
				</div>
			</div>
			<div id="statis6" class="statis6 animate__animated" v-if="isAuth('orders','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang6"></span>
				</div>
				<div class="right">
					<div class="num">{{ordersCount}}</div>
					<div class="name">订单总数</div>
				</div>
			</div>
		</div>
		<!-- statis -->
		<div id="news-box" class="news-box animate__animated">
			<div class="news-title">
				公告资讯
			</div>
			<div class="news-list">
				<div class="news-item" v-for="(item,index) in newsList" :index="index" @click="newsDetailClick(item)">
					<div class="news-text">
						{{item.title}}
					</div>
					<div class="news-img-box">
						<img :src="$base.url + item.picture" alt="">
					</div>
					<div class="news-desc">
						{{item.introduction}}
					</div>
					<div class="news-time">
						{{item.addtime}}
					</div>
				</div>
			</div>
		</div>
		<el-dialog :visible.sync="newsVisible" title="公告资讯" :append-to-body="true" width="60%">
			<div style="width: 100%;text-align: center;font-size: 20px;color: #000;padding: 0 0 20px;font-weight: bold;">{{newsDetail.title}}</div>
			<div style="width: 100%;">
				<div class="ql-snow ql-editor" v-html="newsDetail.content"></div>
			</div>
		</el-dialog>
	
		<!-- echarts -->
		<!-- 7 -->
		<div class="type7">
			<div class="echarts1 animate__animated" v-if="isAuth('yonghu','首页统计',2)">
				<div id="yonghuChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts2 animate__animated" v-if="isAuth('shangjia','首页统计',2)">
				<div id="shangjiaChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts3 animate__animated" v-if="isAuth('hanfufuzhuang','首页统计',2)">
				<div id="hanfufuzhuangChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts4 animate__animated" v-if="isAuth('minzufuzhuang','首页统计',2)">
				<div id="minzufuzhuangChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts5 animate__animated" v-if="isAuth('fuzhuangzulin','首页统计',2)">
				<div id="fuzhuangzulinChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts6 animate__animated" v-if="isAuth('orders','首页统计',2)">
				<div id="ordersChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts7 animate__animated" v-if="isAuth('orders','首页统计',2)">
				<div id="ordersChart2" style="width: 100%;height: 100%"></div>
			</div>
		</div>
		<!-- echarts -->
	</div>
</template>
<script>
import 'animate.css'
//7
import router from '@/router/router-static'
import * as echarts from 'echarts'
export default {
	data() {
		return {
			yonghuCount: 0,
			shangjiaCount: 0,
			hanfufuzhuangCount: 0,
			minzufuzhuangCount: 0,
			fuzhuangzulinCount: 0,
			ordersCount: 0,
			line: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":15,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#FF7700","#dc3dfa","#76bd9e","#3b43f7","#73c0de","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"legend":{"padding":0,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":14,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":20,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"animationDuration":6000,"symbol":"emptyCircle","label":{"color":"#FA6B04","show":true,"position":"top"},"symbolSize":[5,5],"symbolOffset":[0,1],"animation":true},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"}},
			bar: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":12,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#FF7700","#FF004E","#FF8DB1","#FFEAD8","#E5E5E5","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"legend":{"padding":0,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":14,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":20,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"grid":{"right":"20","top":"60","left":"20","bottom":"20","containLabel":true},"series":{"barWidth":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"color":"","shadowBlur":0,"barBorderRadius":[5,5,15,15],"borderWidth":0,"opacity":1,"shadowColor":"#000"},"colorBy":"data","label":{"color":"#FA6B04","show":true,"position":"top"},"barCategoryGap":"30%"},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"subtext":"","shadowBlur":0,"bottom":"auto","show":true,"right":"auto","subtextStyle":{"padding":[5,0,0,0],"borderColor":"red","color":"red","borderWidth":10},"top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"base":{"animate":false,"interval":2000}},
			pie: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#FF7700","#FF004E","#FF8DB1","#FFEAD8","#73c0de","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"title":{"borderType":"solid","padding":[5,0,0,0],"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":14,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"padding":[5,0,0,0],"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"orient":"horizontal","shadowBlur":0,"bottom":"auto","itemHeight":4,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":0,"top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"80%","itemWidth":4,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#666","color":"inherit","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#666","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"#964afb","shadowBlur":0,"width":2,"type":"solid","opacity":1,"shadowColor":"#000"},"length2":14,"smooth":false}}},
			funnel: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#FF7700","#FF004E","#FF8DB1","#FFEAD8","#73c0de","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"title":{"borderType":"solid","padding":2,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"center","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#666","textShadowColor":"transparent","fontSize":14,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"#ccc","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"padding":5,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"orient":"vertical","shadowBlur":0,"bottom":"auto","itemHeight":4,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"left","borderWidth":0,"width":"auto","itemWidth":4,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":20,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#000","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#fff","color":"","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#fff","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"#000"},"length2":14,"smooth":false}}},
			boardBase: {"funnelNum":8,"lineNum":12,"radarNum":8,"gaugeNum":8,"barNum":12,"pieNum":10},
			gauge: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#FF7700","#FF004E","#FF8DB1","#FFEAD8","#73c0de","#89e6d8","#4495ac","#9a60b4","#ea7ccc"],"title":{"top":"top","left":"left","textStyle":{"fontSize":14,"lineHeight":24,"color":"#333","fontWeight":600}},"series":{"pointer":{"offsetCenter":[0,"10%"],"icon":"path://M2.9,0.7L2.9,0.7c1.4,0,2.6,1.2,2.6,2.6v115c0,1.4-1.2,2.6-2.6,2.6l0,0c-1.4,0-2.6-1.2-2.6-2.6V3.3C0.3,1.9,1.4,0.7,2.9,0.7z","width":8,"length":"80%"},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"opacity":0.5,"shadowBlur":1,"shadowColor":"#000"},"roundCap":true},"anchor":{"show":true,"itemStyle":{"color":"inherit"},"size":18,"showAbove":true},"emphasis":{"disabled":false},"progress":{"show":true,"roundCap":true,"overlap":true},"splitNumber":25,"detail":{"formatter":"{value}","backgroundColor":"inherit","color":"#fff","borderRadius":3,"width":20,"fontSize":12,"height":10},"title":{"fontSize":14},"animation":true}},
			radar: {"backgroundColor":"transparent","radar":{"shape":"circle"},"color":["#365E77","#DF308C","#0CB906","#7690cb","#49ada0","#5BBAEC","#a68a28","#EE142F","#FFE9E9"],"legend":{"padding":5,"itemGap":5,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"orient":"vertical","shadowBlur":0,"bottom":"auto","itemHeight":4,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"right","borderWidth":0,"width":"auto","itemWidth":4,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#7987FD"}},"title":{"top":"top","left":"left","textStyle":{"textBorderWidth":0,"color":"#365E77","textShadowColor":"transparent","fontSize":14,"lineHeight":14,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0}}},
			newsList: [],
			newsDetail: {},
			newsVisible: false,
			indexBgUrl: '',
			indexLogoUrl: '',
		};
	},
	mounted(){
		this.init();
		this.getyonghuCount();
		if(this.isAuth('yonghu','首页统计',2)){
			this.yonghuChat1();
		}
		this.getshangjiaCount();
		if(this.isAuth('shangjia','首页统计',2)){
			this.shangjiaChat1();
		}
		this.gethanfufuzhuangCount();
		if(this.isAuth('hanfufuzhuang','首页统计',2)){
			this.hanfufuzhuangChat1();
		}
		this.getminzufuzhuangCount();
		if(this.isAuth('minzufuzhuang','首页统计',2)){
			this.minzufuzhuangChat1();
		}
		this.getfuzhuangzulinCount();
		if(this.isAuth('fuzhuangzulin','首页统计',2)){
			this.fuzhuangzulinChat1();
		}
		this.getordersCount();
		if(this.isAuth('orders','首页统计',2)){
			this.ordersChat1();
		}
		if(this.isAuth('orders','首页统计',2)){
			this.ordersChat2();
		}
		window.addEventListener('scroll', this.handleScroll)
		setTimeout(()=>{
			this.handleScroll()
		},100)
	},
	created() {
		this.$http.get('config/info?name=bIndexBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.$http.get('config/info?name=bHomeLogo',).then(rs=>{this.indexLogoUrl = rs.data.data?rs.data.data.value:''})
	},
	computed: {
		sessionForm() {
			return JSON.parse(this.$storage.getObj('userForm'))
		},
		avatar(){
			return this.$storage.get('headportrait')?this.$storage.get('headportrait'):''
		},
	},
	methods:{
		handleScroll() {
			let arr = [
				{id:'home-title',css:'animate__'},
				{id:'statis1',css:'animate__'},
				{id:'statis2',css:'animate__'},
				{id:'statis3',css:'animate__'},
				{id:'statis4',css:'animate__'},
				{id:'statis5',css:'animate__'},
				{id:'statis6',css:'animate__'},
				{id:'news-box',css:'animate__'},
				{id:'yonghuChart1',css:'animate__'},
				{id:'shangjiaChart1',css:'animate__'},
				{id:'hanfufuzhuangChart1',css:'animate__'},
				{id:'minzufuzhuangChart1',css:'animate__'},
				{id:'fuzhuangzulinChart1',css:'animate__'},
				{id:'ordersChart1',css:'animate__'},
				{id:'ordersChart2',css:'animate__'},
			]
			
			for (let i in arr) {
				let doc = document.getElementById(arr[i].id)
				if (doc) {
					let top = doc.offsetTop
					let win_top = window.innerHeight + window.pageYOffset
					// console.log(top,win_top)
					if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
						// console.log(doc)
						doc.classList.add(arr[i].css)
					}
				}
			}
		},
		// 统计图动画
		myChartInterval(type, xAxisData, seriesData, myChart) {
			this.$nextTick(() => {
				setInterval(() => {
					let xAxis = xAxisData.shift()
					xAxisData.push(xAxis)
					let series = seriesData.shift()
					seriesData.push(series)
				
					if (type == 1) {
						myChart.setOption({
							xAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
					if (type == 2) {
						myChart.setOption({
							yAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
				}, $template2.back.board.bar.base.interval);
			})
		},
		changeStatQuery(arr) {
			if(arr.length==1) {
				if(arr[0] == 'users'&&this.$storage.get("sessionTable")=='users') {
					return true
				}
			}
			let role = this.$storage.get('role')
			for(let x in arr) {
				if(arr[x] == role) {
					return true
				}
			}
			return false
		},
		init(){
			if(this.$storage.get('Token')){
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code != 0) {
						router.push({ name: 'login' })
					}
				});
			}else{
				router.push({ name: 'login' })
			}
			this.getNewsList()
		},
		getNewsList(){
			let params = {
				page: 1,
				limit: 5,
				sort: 'addtime',
				order: 'desc',
			}
			this.$http({
				url: `news/list`,
				method: "get",
				params: params
			}).then(res => {
				if(res.data&&res.data.code==0){
					this.newsList = res.data.data.list
				}
			});
		},
		newsDetailClick(row){
			this.newsDetail = row
			this.newsVisible = true
		},
		getyonghuCount() {
			this.$http({
				url: `yonghu/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.yonghuCount = data.data
				}
			})
		},
		yonghuChat1(e=null) {
			this.$nextTick(()=>{
				var yonghuChart1 = echarts.init(document.getElementById("yonghuChart1"),'macarons');
				let params = {}
				this.$http({
					url: "yonghu/group/xingbie",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						if(this.boardBase&&this.boardBase.gaugeNum>6){
							this.boardBase.gaugeNum = 6
						}
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.gaugeNum){
								break;
							}
							xAxis.push(res[i].xingbie);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].xingbie
							})
						}
						var option = {};
						let titleObj = this.gauge.title
						titleObj.text = '用户统计'
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.gauge.tooltip?this.gauge.tooltip:{})
						
						for(let x=0;x<pArray.length;x++){
							pArray[x] = Object.assign(pArray[x], {
								title: {
									offsetCenter: [String((-200 + (x) * 80) + '%'), '80%']
								},
								detail: {
									offsetCenter: [String((-200 + (x) * 80) + '%'), '105%']
								}
							})
						}
						let seriesObj = {
							data: pArray,
							type: 'gauge',
						}
						seriesObj = Object.assign(seriesObj, this.gauge.series)
						const gridObj = this.gauge.grid
						option = {
							backgroundColor: this.gauge.backgroundColor,
							color: this.gauge.color,
							title: titleObj,
							tooltip: tooltipObj,
							series: [seriesObj],
							grid: gridObj
						}
						// 使用刚指定的配置项和数据显示图表。
						yonghuChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							yonghuChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getshangjiaCount() {
			this.$http({
				url: `shangjia/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.shangjiaCount = data.data
				}
			})
		},
		shangjiaChat1(e=null) {
			this.$nextTick(()=>{
				var shangjiaChart1 = echarts.init(document.getElementById("shangjiaChart1"),'macarons');
				let params = {}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				this.$http({
					url: "shangjia/group/xingbie",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.pieNum){
								break;
							}
							xAxis.push(res[i].xingbie);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].xingbie
							})
						}
						var option = {};
						let titleObj = this.pie.title
						titleObj.text = '商家统计'
						
						const legendObj = this.pie.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c} ({d}%)'}
						tooltipObj = Object.assign(tooltipObj , this.pie.tooltip?this.pie.tooltip:{})
						
						let seriesObj = {
							type: 'pie',
							radius: '55%',
							center: ['50%', '60%'],
							data: pArray,
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
								}
							}
						}
						seriesObj = Object.assign(seriesObj , this.pie.series)
						const gridObj = this.pie.grid
						option = {
							backgroundColor: this.pie.backgroundColor,
							color: this.pie.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						shangjiaChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							shangjiaChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		gethanfufuzhuangCount() {
			this.$http({
				url: `hanfufuzhuang/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.hanfufuzhuangCount = data.data
				}
			})
		},
		hanfufuzhuangChat1(e=null) {
			this.$nextTick(()=>{
				var hanfufuzhuangChart1 = echarts.init(document.getElementById("hanfufuzhuangChart1"),'macarons');
				let params = {}
				this.$http({
					url: `hanfufuzhuang/value/fuzhuangmingcheng/alllimittimes`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].fuzhuangmingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].fuzhuangmingcheng
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '汉服库存统计'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'value'
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						hanfufuzhuangChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							hanfufuzhuangChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getminzufuzhuangCount() {
			this.$http({
				url: `minzufuzhuang/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.minzufuzhuangCount = data.data
				}
			})
		},
		minzufuzhuangChat1(e=null) {
			this.$nextTick(()=>{
				var minzufuzhuangChart1 = echarts.init(document.getElementById("minzufuzhuangChart1"),'macarons');
				let params = {}
				this.$http({
					url: `minzufuzhuang/value/fuzhuangmingcheng/alllimittimes`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].fuzhuangmingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].fuzhuangmingcheng
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '民族服装库存'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						const gridObj = this.line.grid
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
							areaStyle: {},
							smooth: true
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						minzufuzhuangChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							minzufuzhuangChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getfuzhuangzulinCount() {
			this.$http({
				url: `fuzhuangzulin/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.fuzhuangzulinCount = data.data
				}
			})
		},
		fuzhuangzulinChat1(e=null) {
			this.$nextTick(()=>{
				var fuzhuangzulinChart1 = echarts.init(document.getElementById("fuzhuangzulinChart1"),'macarons');
				let params = {}
				this.$http({
					url: "fuzhuangzulin/group/fuzhuangfenlei",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].fuzhuangfenlei);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].fuzhuangfenlei
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '租赁统计'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'value'
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						fuzhuangzulinChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							fuzhuangzulinChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getordersCount() {
			this.$http({
				url: `orders/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.ordersCount = data.data
				}
			})
		},
		ordersChat1(e=null) {
			this.$nextTick(()=>{
				var ordersChart1 = echarts.init(document.getElementById("ordersChart1"),'macarons');
				let params = {}
				this.$http({
					url: `orders/value/addtime/buynumber/日`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].addtime);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].addtime
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '日销量统计'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'value'
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'category'
						yAxisObj.data = xAxis
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						ordersChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							ordersChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		ordersChat2(e=null) {
			this.$nextTick(()=>{

				var ordersChart2 = echarts.init(document.getElementById("ordersChart2"),'macarons');
				let params = {}
				this.$http({
					url: `orders/value/addtime/total/日`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].addtime);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].addtime
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '日销额统计'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						const gridObj = this.line.grid
						
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj,
						};
						// 使用刚指定的配置项和数据显示图表。
						ordersChart2.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							ordersChart2.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

	}
};
</script>
<style lang="scss" scoped>
	.home-content {
		padding: 0 30px 30px;
		background: url(http://codegen.caihongy.cn/20250826/9c566af26d2e4baca85799a2893fb657.png) no-repeat center top / cover;
		display: flex;
		width: 100%;
		min-height: 100vh;
		flex-wrap: wrap;
		.home-title {
			padding: 10px 0 0;
			box-shadow: none;
			margin: 10px 0;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			transition: 0.3s;
			.titles {
				padding: 0;
				color: #333;
				font-size: 30px;
				line-height: 60px;
				span {
				}
			}
		}
		.home-title:hover {
			transform: translate3d(0, 0px, 0);
		}
		.statis-box {
			margin: 0;
			background: none;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.statis1 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFF39F;
						color: #fff;
						background:  linear-gradient( 180deg, #FFD500 0%, #FDAF01 50%, #FA6B04 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 20px 0 10px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis1:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis2 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFC1D3;
						color: #fff;
						background: linear-gradient( 180deg, #FFFFFF 0%, #FF8DB1 50%, #FF004E 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 20px 0 10px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis2:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis3 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFC1D3;
						color: #fff;
						background: linear-gradient( 180deg, #FFFFFF 0%, #FF8DB1 50%, #FF004E 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis3:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis4 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFF39F;
						color: #fff;
						background:  linear-gradient( 180deg, #FFD500 0%, #FDAF01 50%, #FA6B04 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis4:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis5 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFF39F;
						color: #fff;
						background:  linear-gradient( 180deg, #FFD500 0%, #FDAF01 50%, #FA6B04 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis5:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis6 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFC1D3;
						color: #fff;
						background: linear-gradient( 180deg, #FFFFFF 0%, #FF8DB1 50%, #FF004E 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis6:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis7 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFC1D3;
						color: #fff;
						background: linear-gradient( 180deg, #FFFFFF 0%, #FF8DB1 50%, #FF004E 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis7:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis8 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFF39F;
						color: #fff;
						background:  linear-gradient( 180deg, #FFD500 0%, #FDAF01 50%, #FA6B04 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis8:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis9 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFF39F;
						color: #fff;
						background:  linear-gradient( 180deg, #FFD500 0%, #FDAF01 50%, #FA6B04 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis9:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.statis10 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 25px 20px;
				margin: 10px;
				background: #fff;
				display: flex;
				width: calc(20% - 20px);
				justify-content: center;
				flex-wrap: wrap;
				transition: 0.3s;
				height: 228px;
				.left {
					background: none;
					display: flex;
					width: 100%;
					align-items: center;
					height: 40px;
					.iconfont {
						border-radius: 8px;
						padding: 0;
						box-shadow: 0px 3px 6px 1px #FFF0E8, inset 0px 3px 6px 1px #FFC1D3;
						color: #fff;
						background: linear-gradient( 180deg, #FFFFFF 0%, #FF8DB1 50%, #FF004E 100%);
						font-weight: 500;
						width: 66px;
						font-size: 48px;
						line-height: 66px;
						text-align: center;
						height: 66px;
					}
				}
				.right {
					display: flex;
					width: 100%;
					justify-content: center;
					flex-wrap: wrap;
					.num {
						margin: 5px 0;
						color: #333333;
						font-weight: 600;
						width: 100%;
						font-size: 36px;
						line-height: 24px;
						height: 24px;
						order: 3;
					}
					.name {
						margin: 5px 0;
						color: #333333;
						width: 100%;
						font-size: 18px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis10:hover {
				box-shadow: 0px 4px 3px #8558ff50;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
		}
		.news-box {
			border: 0px solid #00000050;
			border-radius: 24px;
			padding: 10px 20px;
			margin: 10px;
			flex-direction: column;
			flex: 1.5;
			background: #fff;
			display: flex;
			width: 65%;
			justify-content: center;
			align-items: center;
			transition: 0.3s;
			.news-title {
				color: #000;
				font-weight: bold;
				width: 100%;
				font-size: 30px;
				line-height: 1;
			}
			.news-list {
				margin: 30px;
				display: flex;
				width: 100%;
				justify-content: space-between;
				align-items: center;
				flex-wrap: wrap;
			}
			.news-item {
				border: 1px solid #DBDBDB;
				cursor: pointer;
				padding: 0 20px;
				display: flex;
				width: 100%;
				justify-content: space-between;
				align-items: center;
				height: 44px;
				.news-text {
					overflow: hidden;
					color: #212D3F;
					white-space: nowrap;
					flex: 1;
					font-weight: 500;
					width: 100%;
					font-size: 15px;
					line-height: 2;
					text-overflow: ellipsis;
				}
				.news-img-box {
					margin: 0 10px 0 0;
					overflow: hidden;
					display: none;
					width: auto;
					height: auto;
					img {
						object-fit: cover;
						width: 60px;
						height: 60px;
					}
				}
				.news-desc {
					overflow: hidden;
					color: #666;
					white-space: nowrap;
					flex: 1;
					display: none;
					width: 100%;
					text-overflow: ellipsis;
				}
				.news-time {
					color: #212D3F;
					font-size: 12px;
				}
			}
		}
		.news-box:hover {
			box-shadow: 0px 3px 6px 1px #FFEAD8;
			transform: translate3d(0, 3px, 0);
			z-index: 1;
			background: rgba(255,255,255,1);
		}
		// echarts7
		.type7 {
			padding: 0;
			align-content: flex-start;
			background: none;
			display: flex;
			width: 100%;
			justify-content: space-between;
			flex-wrap: wrap;
			height: auto;
			.echarts1 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts1:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts2 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts2:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts3 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts3:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts4 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts4:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts5 {
				border: 0px solid #00000050;
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts5:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts6 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 486px;
			}
			.echarts6:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts7 {
				border-radius: 24px;
				padding: 20px;
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: 100%;
				transition: 0.3s;
				height: 486px;
			}
			.echarts7:hover {
				box-shadow: 0px 3px 6px 1px #FFEAD8;
				transform: translate3d(0, 3px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
		}
	}
	
	.echarts-flag-2 {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
		padding: 10px 20px;
		background: rebeccapurple;
	
		&>div {
			width: 32%;
			height: 300px;
			margin: 10px 0;
			background: rgba(255,255,255,.1);
			border-radius: 8px;
			padding: 10px 20px;
		}
	}
	.animate__animated {
		animation-fill-mode: none;
	}
</style>
