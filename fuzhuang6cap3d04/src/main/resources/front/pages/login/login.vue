<template>
	<view class="content">
		<view class="login-box" :style="{'backgroundImage': indexBgUrl?`url(${$assetUrl(indexBgUrl)})`:''}">
			<view :style='{"width":"100%","padding":"24rpx","position":"relative","display":"block","height":"auto"}'>
				<image :style='{"width":"160rpx","margin":"0 auto 24rpx auto","borderRadius":"8rpx","display":"none","height":"160rpx"}' :src="indexLogoUrl?($assetUrl(indexLogoUrl)):'http://codegen.caihongy.cn/20250602/fb822fb730124b16b958687fd2b13048.jpg'" mode="aspectFill"></image>
				<view v-if="loginType==1" :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' class="uni-form-item uni-column">
					<view :style='{"whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"88rpx","fontSize":"28rpx","minWidth":"180rpx"}' class="label">账号：</view>
					<input v-model="username" :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' type="text" class="uni-input" name="" placeholder="请输入账号" />
				</view>
				<view v-if="loginType==1" :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' class="uni-form-item uni-column">
					<view :style='{"whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"88rpx","fontSize":"28rpx","minWidth":"180rpx"}' class="label">密码：</view>
					<input v-model="password" password :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' type="password" class="uni-input" name="" placeholder="请输入密码" />
				</view>
				<view v-if="roleNum>1&&loginType<=2" :style='{"width":"100%","margin":"0 0 24rpx 0","alignItems":"center","display":"flex","height":"auto"}'>
					<view :style='{"whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"88rpx","fontSize":"28rpx","minWidth":"180rpx"}' class="label">用户类型：</view>
					<picker @change="optionsChange" :value="index" :range="options" :style='{"padding":"0 20rpx 0 20rpx","borderColor":"#ffaa3380","color":"#ffaa33","borderRadius":"0px","flex":"1","borderWidth":"0 0 2rpx","lineHeight":"88rpx","fontSize":"28rpx","borderStyle":"solid"}'>
						<view class="uni-picker-type">{{options[index]}}</view>
					</picker>
				</view>
				

				<view v-if="flag" class="mask" style="position: fixed;z-index: 998;top: 0;right: 0;left: 0;bottom: 0;background: rgba(0,0,0,.5);"></view>
				<view v-if="flag" class="verify">
					<view class="title">身份验证</view>
					<view class="icon iconfont icon-guanbi1 cancel" @click="cancel"></view>
					<view class="verify-body">
						<view class="verify-content">
							<image class="verify-image" style="transition: all 0 linear;" :src="image.url" mode="" :style="{
								width: option.imgSize.width,
								height: option.imgSize.height,
								transform: 'rotate(' + moveRotate + 'deg)'
							}"></image>
							<view v-if="status == 2" class="icon iconfont icon-dagou"></view>
							<view v-if="status == 3" class="icon iconfont icon-guanbi2"></view>
						</view>
						<view class="verify-bar">
							<view class="text">滑动将图片转正</view>
							<!-- <view class="slide-bar" :style="{width: parseInt(blockSize.width) + parseInt(deltaX) + 'rpx',borderColor: status == 0 ? '' : (status == 1 ? active : (status == 2 ? success : error))}"> -->
							<view class="slide-bar" :class="status == 0 ? '' : (status == 1 ? 'active' : (status == 2 ? 'success' : 'error'))" :style="{width: parseInt(slideSize.width) + parseInt(deltaX) + 'px'}">
								<view class="slide-block" :class="status == 0 ? '' : (status == 1 ? 'active' : (status == 2 ? 'success' : 'error'))" :style="{left: deltaX}" @touchstart="touchStart" @touchmove="touchMove" @touchend="touchEnd">
									<view class="icon iconfont icon-gengduo1 icon-right"></view>
								</view>
							</view>
						</view>
					</view>
				</view>
				
				<button v-if="loginType==1||loginType==3||loginType==4" class="btn-submit" @tap="onLoginTap" type="primary" :style='{"border":"0","padding":"0px","margin":"24rpx 0 24rpx 0","color":"#333","borderRadius":"8rpx","background":"#ffdb03","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}'>登陆</button>
				<button v-if="loginType==2" class="btn-submit" @tap="onFaceLoginTap" type="primary" :style='{"border":"0","padding":"0px","margin":"24rpx 0 24rpx 0","color":"#333","borderRadius":"8rpx","background":"#ffdb03","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}'>人脸识别登录</button>
				<view class="links" :style='{"padding":"0","margin":"0 0 24rpx 0","flexWrap":"wrap","display":"flex","width":"100%","justifyContent":"space-between","height":"auto"}'>
					<view class="link-highlight" @tap="onRegisterTap('yonghu')" :style='{"padding":"0","margin":"0 20rpx 20rpx 0","fontSize":"28rpx","color":"#333"}'>注册用户</view>
				</view>
				
				<view class="idea1" :style='{"width":"100%","background":"#ff0000","display":"none","height":"80rpx"}'>idea1</view>
				<view class="idea2" :style='{"width":"100%","background":"#ff0000","display":"none","height":"80rpx"}'>idea2</view>
				<view class="idea3" :style='{"width":"100%","background":"#ff0000","display":"none","height":"80rpx"}'>idea3</view>
			</view>
		</view>
	</view>
</template>

<script>
	import menu from '@/utils/menu'
	export default {
		data() {
			return {
				username: '',
				password: '',
				loginType:1,
				codes: [{
					num: 1,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 2,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 3,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}, {
					num: 4,
					color: '#000',
					rotate: '10deg',
					size: '16px'
				}],
				options: [
					'请选择登录用户类型',
				],
				optionsValues: [
					'',
					'yonghu',
				],
				index: 0,
				roleNum:0,



				option: {"imgName":[{"name":"001.jpg","uid":1754528955129,"url":"http://codegen.caihongy.cn/20250807/6fa7116989d94c42bdfacd6a288c40fa.jpg","status":"success"},{"name":"002.jpg","uid":1754528958394,"url":"http://codegen.caihongy.cn/20250807/caf9b183f7024d5289507b8771ff48d7.jpg","status":"success"}],"imgSize":{"width":"400rpx","height":"400rpx"},"vOffset":5},
				minRotate: 0.15,
				maxRotate: 0.85,
				deltaX: 0,
				image: '',
				status: 0,
				rotate: 0,
				moveRotate: 0,
				barSize: {
					width: 0,
					height: 0,
				},
				slideSize: {
					width: 0,
					height: 0,
				},
				flag: false,
				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		onLoad() {
			let options = ['请选择登录用户类型'];
			let menus = menu.list();
			this.menuList = menus;
			for(let i=0;i<this.menuList.length;i++){
				if(this.menuList[i].hasFrontLogin=='是'){
					options.push(this.menuList[i].roleName);
					this.roleNum++;
				}
			}
			if(this.roleNum==1) {
				this.index = 1;
			}	
			this.options = options;
			this.styleChange()
			
		},
		onShow() {
		},
		mounted() {
		},
		methods: {


			async init() {
				// 图片
				if (this.option.imgName.length) {
					let index = Math.round(Math.random() * (this.option.imgName.length - 1))
					this.image = this.option.imgName[index]
				}
				
				// 随机旋转角度
				this.rotate = this.randomNum(this.maxRotate, this.minRotate)
				this.moveRotate = this.rotate
				
				// bar
				let barSize = await this.uGetRect(".verify-bar")
				this.barSize.width = barSize.width
				this.barSize.height = barSize.height
				
				// slide
				let slideSize = await this.uGetRect(".slide-block")
				this.slideSize.width = slideSize.width
				this.slideSize.height = slideSize.height
			},
			touchStart(event) {
				this.startX = event.touches[0].clientX
				
				this.status = 1
			},
			touchMove(event) {
				const currentX = event.touches[0].clientX;
				const deltaX = currentX - this.startX;
				
				if (deltaX <= 0) {
					this.deltaX = '0px'
				} else if(deltaX >= this.barSize.width - this.slideSize.width) {
					this.deltaX = this.barSize.width - this.slideSize.width + 'px'
				} else {
					this.deltaX = deltaX + 'px'
				}
				
				let moveRotate = 360 / (this.barSize.width - this.slideSize.width) * parseInt(this.deltaX)
				this.moveRotate = (this.rotate + moveRotate).toFixed(2)
			},
			touchEnd() {
				let rotate = 360 - this.rotate
				
				if (this.moveRotate <= 360 + this.option.vOffset && this.moveRotate >= 360 - this.option.vOffset) {
					this.status = 2
					
					setTimeout(()=>{
						this.flag = false
						this.loginPost()
						this.startX = 0
						this.deltaX = 0
						this.status = 0
					}, 1500)
				} else {
					this.status = 3
					setTimeout(()=>{
						this.startX = 0
						this.deltaX = 0
						this.status = 0
						
						this.init()
					}, 500)
				}
			},
			cancel() {
				this.flag = false
			},
			uGetRect(selector, all) {
				return new Promise(resolve => {
					uni.createSelectorQuery()
					.in(this)
					[all ? 'selectAll' : 'select'](selector)
					.boundingClientRect(rect => {
						if (all && Array.isArray(rect) && rect.length) {
							resolve(rect);
						}
						if (!all && rect) {
							resolve(rect);
						}
					})
					.exec();
				});
			},
			randomNum(max, min = 0) {
				return Math.round((Math.random() * (max - min) + min) * 360)
			},
			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appLoginBackgroundImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appLoginLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
			},
			onRegisterTap(tableName) {
				uni.setStorageSync("loginTable", tableName);
				this.$utils.jump('../register/register')
			},
			async onLoginTap() {
				if(this.loginType==1) {
					if (!this.username) {
						this.$utils.msg('请输入用户名')
						return
					}
					if (!this.password) {
						this.$utils.msg('请输入用户密码')
						return
					}
					if (!this.optionsValues[this.index]) {
						this.$utils.msg('请选择登录用户类型')
						return
					}
				}

				this.flag = true
				this.$nextTick(()=>{
					this.init()
				})


			},
			async loginPost() {
				let that = this
				let res = await this.$api.login(`${this.optionsValues[this.index]}`, {
					username: this.username,
					password: this.password
				});
				uni.removeStorageSync("useridTag");
				uni.setStorageSync("appToken", res.token);
				uni.setStorageSync("nickname",this.username);
				uni.setStorageSync("nowTable", `${this.optionsValues[this.index]}`);
				res = await this.$api.session(`${this.optionsValues[this.index]}`);
				if(res.data.touxiang) {
					uni.setStorageSync('frontHeadportrait', res.data.touxiang);
				} else if(res.data.headportrait) {
					uni.setStorageSync('frontHeadportrait', res.data.headportrait);
				}
				uni.setStorageSync('userSession',JSON.stringify(res.data))
				// 保存用户id
				uni.setStorageSync("appUserid", res.data.id);
				if(res.data.vip) {
					uni.setStorageSync("vip", res.data.vip);
				}
				uni.setStorageSync("appRole", `${this.options[this.index]}`);
				this.$utils.tab('../index/index');
			},
			optionsChange(e) {
				this.index = e.target.value
			}
		}
	}
</script>

<style lang="scss" scoped>
	page {
		height: 100%;
	}
	
	.content {
		height: 100%;
		box-sizing: border-box;
	}
	.login-box {
		padding: 300rpx 24rpx 24rpx 24rpx;
		background: url(http://codegen.caihongy.cn/20250805/78f3e56231c743978b82a555270e9b5f.png) no-repeat center top / cover,#fff;
		width: 100%;
		min-height: 100%;
		height: auto;
	}


	.verify {
		border-radius: 40rpx;
		padding: 0 40rpx 40rpx;
		transform: translate3d(-50%,-50%,0);
		z-index: 999;
		top: 50%;
		left: 50%;
		background: #fff;
		position: fixed;
	}
	
	.verify .title {
		color: #000;
		font-size: 36rpx;
		line-height: 80rpx;
		text-align: center;
	}
	
	.verify .cancel {
		cursor: pointer;
		padding: 20rpx;
		z-index: 1;
		top: 0;
		font-size: 40rpx;
		position: absolute;
		right: 0;
	}
	
	.verify .verify-body {
		width: 400rpx;
		height: auto;
	}
	
	.verify .verify-body .verify-content {
		border-radius: 100%;
		overflow: hidden;
		width: 400rpx;
		position: relative;
		height: 400rpx;
	}
	
	.verify .verify-body .verify-content .icon {
		padding: 160rpx;
		color: #fff;
		display: flex;
		font-size: 200rpx;
		background-position: center center;
		background-color: #00000030;
		border-radius: 100%;
		background-repeat: no-repeat;
		top: 0;
		left: 0;
		width: 400rpx;
		justify-content: center;
		align-items: center;
		position: absolute;
		height: 400rpx;
	}
	
	.verify .verify-body .verify-bar {
		border-radius: 80rpx;
		margin: 20rpx 0 0;
		background: #f7f7f7;
		clear: both;
		width: 100%;
		position: relative;
		height: 80rpx;
	}
	
	.verify .verify-body .verify-bar .text {
		overflow: hidden;
		top: 0;
		color: #333;
		white-space: nowrap;
		left: 0;
		width: 100%;
		font-size: 32rpx;
		line-height: 80rpx;
		position: absolute;
		text-overflow: ellipsis;
		text-align: center;
		height: 80rpx;
	}
	
	.verify .verify-body .verify-bar .slide-bar {
		border: 2rpx solid #5cb85c50;
		border-radius: 80rpx;
		top: 0;
		left: 0;
		background: #5cb85c30;
		width: 80rpx;
		position: absolute;
		height: 80rpx;
	}
	
	.verify .verify-body .verify-bar .slide-bar.active {
		border: 2rpx solid #1a91ed;
	}
	
	.verify .verify-body .verify-bar .slide-bar.error {
		border: 2rpx solid #ff0000;
	}
	
	.verify .verify-body .verify-bar .slide-bar.success {
		border: 2rpx solid #5cb85c;
	}
	
	.verify .verify-body .verify-bar .slide-bar .slide-block {
		border: 2rpx solid #e0e0e0;
		border-radius: 80rpx;
		top: 0;
		color: #666;
		left: 0;
		background: #fff;
		display: flex;
		width: 80rpx;
		justify-content: center;
		align-items: center;
		position: absolute;
		height: 80rpx;
	}
	
	.verify .verify-body .verify-bar .slide-bar .slide-block.active {
		color: #fff;
		background: #1a91ed;
	}
	
	.verify .verify-body .verify-bar .slide-bar .slide-block.error {
		color: #fff;
		background: #ff0000;
	}
	
	.verify .verify-body .verify-bar .slide-bar .slide-block.success {
		color: #fff;
		background: #5cb85c;
	}
	
	.verify .verify-body .verify-bar .slide-bar .slide-block .icon-right {
		color: inherit;
		font-size: 36rpx;
	}

</style>
