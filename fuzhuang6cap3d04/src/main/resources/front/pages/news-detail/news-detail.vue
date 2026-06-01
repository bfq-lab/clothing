<template>
	<view :style='{"minHeight":"100%","padding":"0 24rpx","flexWrap":"wrap","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}'>
		<view class="title" :style='{"borderColor":"#ffaa3380","margin":"0 0 20rpx 0","color":"#333","textAlign":"center","borderWidth":"2rpx 0 2rpx 0","width":"100%","lineHeight":"80rpx","fontSize":"32rpx","borderStyle":"solid","fontWeight":"600"}'>{{detail.title}}</view>
		
		<view :style='{"width":"100%","alignItems":"center","flexWrap":"wrap","justifyContent":"center","display":"flex"}'>
			<view :style='{"width":"100%","padding":"10rpx 0 10rpx 0","textAlign":"center","order":"2"}'>
				<text class="icon iconfont icon-shijian21" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#999"}'></text>
				<text :style='{"color":"#999","lineHeight":"1.5","fontSize":"24rpx"}'>发布时间：{{detail.addtime}}</text>
			</view>
			<view :style='{"padding":"0 20rpx 0 0"}'>
				<text class="icon iconfont icon-geren16" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"24rpx","color":"#999"}'></text>
				<text :style='{"color":"#999","lineHeight":"1.5","fontSize":"24rpx"}'>{{detail.name}}</text>
			</view>
		</view>
		
		<view class="content" :style='{"padding":"20rpx","borderColor":"#ffaa3350","color":"#333","borderWidth":"0 0 2rpx 0","width":"100%","fontSize":"28rpx","borderStyle":"solid","height":"auto","order":"2"}'>
			<rich-text class="ql-snow ql-editor" :nodes="detail.content"></rich-text>
		</view>
		
		<div :style='{"margin":"0px 0 20rpx 0","flex":"1","display":"flex","width":"auto","justifyContent":"space-between","height":"auto","order":"4"}'>
			<div @click="prepDetailClick" :style='{"margin":"0 40rpx 0 0","lineHeight":"80rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#666"}'>上一篇：prev</div>
			<div @click="nextDetailClick" :style='{"lineHeight":"80rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#666"}'>下一篇：next</div>
		</div>
		


	</view>
</template>
<script>
	export default {
		data() {
			return {
				detail: {},
				id: '',
				allList: [],
				currentIndex: 0,
			}
		},
		async onLoad(options) {
			this.id = options.id;
			this.getInfo()
		},
		computed:{
			baseUrl() {
				return this.$assetUrl();
			},
			userid(){
				return uni.getStorageSync('appUserid')
			}
		},
		methods: {
			async getInfo(){
				let res = await this.$api.info('news', this.id)
				res.data.content = res.data.content.replace(/<img/g,'<img style="width: 100%;"');
				this.detail = res.data;
				uni.pageScrollTo({
					scrollTop: 0,
					duration: 100,
				})
				res = await this.$api.list('news',{page:1,limit:100,sort:'addtime',order:'desc'})
				for(let x in res.data.list){
					if(res.data.list[x].id == this.id){
						this.currentIndex = Number(x)
						break
					}
				}
				this.allList = res.data.list
				
			},
			// 上一篇
			prepDetailClick(){
				if(this.currentIndex == 0){
					this.$utils.msg('已经是第一篇了')
					return false
				}
				this.currentIndex--
				this.id = this.allList[this.currentIndex].id
				this.getInfo()
			},
			// 下一篇
			nextDetailClick(){
				if(this.currentIndex == this.allList.length - 1){
					this.$utils.msg('已经是最后一篇了')
					return false
				}
				this.currentIndex++
				this.id = this.allList[this.currentIndex].id
				this.getInfo()
			},
			toDetail(id){
				this.id = id
				this.getInfo()
			},
		}
	}
</script>

<style scoped lang="scss">
	page {
		background: #FFFFFF;
	}
</style>
