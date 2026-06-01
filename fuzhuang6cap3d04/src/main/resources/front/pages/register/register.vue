<template>
<view class="content">
	<view class="register-box" :style="{'backgroundImage': indexBgUrl?`url(${$assetUrl(indexBgUrl)})`:''}">
		<view :style='{"width":"100%","padding":"24rpx","position":"relative","display":"block","height":"auto"}'>
			<image :style='{"width":"160rpx","margin":"0 auto 24rpx auto","borderRadius":"8rpx","display":"none","height":"160rpx"}' :src="indexLogoUrl?($assetUrl(indexLogoUrl)):'http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg'" mode="aspectFill"></image>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">账号：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.zhanghao" v-model="ruleForm.zhanghao"  type="text"  class="uni-input" name="" placeholder="账号" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">密码：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">确认密码：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" @tap="yonghutouxiangTap" class="">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">头像：</view>
				<image :style='{"width":"160rpx","borderRadius":"16rpx","objectFit":"cover","display":"block","height":"160rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"160rpx","borderRadius":"16rpx","objectFit":"cover","display":"block","height":"160rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">姓名：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.xingming" v-model="ruleForm.xingming"  type="text"  class="uni-input" name="" placeholder="姓名" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">性别：</view>
				<picker :style='{"width":"100%","margin":"0 0 24rpx 0","alignItems":"center","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" :disabled="ro.xingbie" @change="yonghuxingbieChange" :value="yonghuxingbieIndex" :range="yonghuxingbieOptions">
					<view>
						<view :style='{"padding":"0 20rpx 0 20rpx","borderColor":"#ffaa3380","color":"#ffaa33","borderRadius":"0px","flex":"1","borderWidth":"0 0 2rpx 0","lineHeight":"88rpx","fontSize":"28rpx","borderStyle":"solid"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">手机号：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.shoujihao" v-model="ruleForm.shoujihao"  type="text"  class="uni-input" name="" placeholder="手机号" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">商家账号：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.shangjiazhanghao" v-model="ruleForm.shangjiazhanghao"  type="text"  class="uni-input" name="" placeholder="商家账号" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">密码：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">确认密码：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" @tap="shangjiatouxiangTap" class="">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">头像：</view>
				<image :style='{"width":"160rpx","borderRadius":"16rpx","objectFit":"cover","display":"block","height":"160rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"160rpx","borderRadius":"16rpx","objectFit":"cover","display":"block","height":"160rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">商家名称：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.shangjiamingcheng" v-model="ruleForm.shangjiamingcheng"  type="text"  class="uni-input" name="" placeholder="商家名称" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">负责人：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.fuzeren" v-model="ruleForm.fuzeren"  type="text"  class="uni-input" name="" placeholder="负责人" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">性别：</view>
				<picker :style='{"width":"100%","margin":"0 0 24rpx 0","alignItems":"center","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" :disabled="ro.xingbie" @change="shangjiaxingbieChange" :value="shangjiaxingbieIndex" :range="shangjiaxingbieOptions">
					<view>
						<view :style='{"padding":"0 20rpx 0 20rpx","borderColor":"#ffaa3380","color":"#ffaa33","borderRadius":"0px","flex":"1","borderWidth":"0 0 2rpx 0","lineHeight":"88rpx","fontSize":"28rpx","borderStyle":"solid"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" class="uni-form-item uni-column">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">联系方式：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' :disabled="ro.lianxifangshi" v-model="ruleForm.lianxifangshi"  type="text"  class="uni-input" name="" placeholder="联系方式" />
			</view>
			<view :style='{"width":"100%","margin":"0 0 24rpx 0","display":"flex","height":"auto"}' v-if="tableName=='shangjia'" @tap="shangjiazizhirenzhengTap" class="">
				<view :style='{"width":"auto","lineHeight":"88rpx","fontSize":"28rpx","whiteSpace":"nowrap","color":"#333","textAlign":"right"}' class="label">资质认证：</view>
				<input :style='{"padding":"0px 24rpx","margin":"0px","borderColor":"#ffaa3380","color":"#333","borderRadius":"0px","flex":"1","background":"#fff","borderWidth":"0 0 2rpx 0","fontSize":"28rpx","borderStyle":"solid","height":"88rpx"}' v-if="ruleForm.zizhirenzheng"  v-model="baseUrl+ruleForm.zizhirenzheng" placeholder="资质认证"></input>
				<image :style='{"width":"160rpx","borderRadius":"16rpx","objectFit":"cover","display":"block","height":"160rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<button :style='{"border":"0","padding":"0px","margin":"24rpx 0 24rpx 0","color":"#333","borderRadius":"8rpx","background":"#ffdb03","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}' class="btn-submit" @tap="register" type="primary">注册</button>
			
			<view class="idea1" :style='{"width":"100%","background":"#ffaa33","display":"none","height":"80rpx"}'>idea1</view>
			<view class="idea2" :style='{"width":"100%","background":"#ffaa33","display":"none","height":"80rpx"}'>idea2</view>
			<view class="idea3" :style='{"width":"100%","background":"#ffaa33","display":"none","height":"80rpx"}'>idea3</view>
		</view>
	</view>
</view>
</template>

<script>
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				yonghuxingbieOptions: [],
				yonghuxingbieIndex: 0,
				shangjiaxingbieOptions: [],
				shangjiaxingbieIndex: 0,
				ruleForm: {
				zhanghao: '',
				mima: '',
				touxiang: '',
				xingming: '',
				xingbie: '',
				shoujihao: '',
				money: 0,
				shangjiazhanghao: '',
				mima: '',
				touxiang: '',
				shangjiamingcheng: '',
				fuzeren: '',
				xingbie: '',
				lianxifangshi: '',
				zizhirenzheng: '',
				shhf: '',
				money: 0,
				status: '',
				},
				ro: {},
				tableName:"",
				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		components: {
			multipleSelect
		},
		computed: {
			baseUrl() {
				return this.$assetUrl();
			},
		},
		async onLoad() {
			let res = [];
			let table = uni.getStorageSync("loginTable");
			this.tableName = table;

			if(this.tableName=='yonghu'){
				// 自定义下拉框值
				this.yonghuxingbieOptions = "男,女".split(',');
				this.ruleForm.xingbie=this.yonghuxingbieOptions[0]
				this.ro = {
					zhanghao: false,
					mima: false,
					touxiang: false,
					xingming: false,
					xingbie: false,
					shoujihao: false,
					money: false,
				}
			}
			if(this.tableName=='shangjia'){
				// 自定义下拉框值
				this.shangjiaxingbieOptions = "男,女".split(',');
				this.ruleForm.xingbie=this.shangjiaxingbieOptions[0]
				this.ro = {
					shangjiazhanghao: false,
					mima: false,
					touxiang: false,
					shangjiamingcheng: false,
					fuzeren: false,
					xingbie: false,
					lianxifangshi: false,
					zizhirenzheng: false,
					sfsh: false,
					shhf: false,
					money: false,
					status: false,
				}
			}
			
			this.styleChange()
		},
		methods: {

			yonghutouxiangTap() {
				if(this.ro.touxiang) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// 下拉变化
			yonghuxingbieChange(e) {
					this.yonghuxingbieIndex = e.target.value
					this.ruleForm.xingbie = this.yonghuxingbieOptions[this.yonghuxingbieIndex]
			},
			shangjiatouxiangTap() {
				if(this.ro.touxiang) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// 下拉变化
			shangjiaxingbieChange(e) {
					this.shangjiaxingbieIndex = e.target.value
					this.ruleForm.xingbie = this.shangjiaxingbieOptions[this.shangjiaxingbieIndex]
			},
			shangjiazizhirenzhengTap() {
				if(this.ro.zizhirenzheng) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.zizhirenzheng = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			toggleTab(str,str1) {
				if(this.ro[str1]){
					return false
				}
				this.$refs[str + str1].show();
			},

			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appRegisterBackgroudImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appRegLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 注册
			async register() {
				
				if((!this.ruleForm.zhanghao) && `yonghu` == this.tableName){
					this.$utils.msg(`账号不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `yonghu` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`yonghu` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.shoujihao&&(!this.$validate.isMobile(this.ruleForm.shoujihao))){
					this.$utils.msg(`手机号应输入手机格式`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.money&&(!this.$validate.isNumber(this.ruleForm.money))){
					this.$utils.msg(`余额应输入数字`);
					return
				}
				if((!this.ruleForm.shangjiazhanghao) && `shangjia` == this.tableName){
					this.$utils.msg(`商家账号不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `shangjia` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`shangjia` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if(`shangjia` == this.tableName && this.ruleForm.lianxifangshi&&(!this.$validate.isMobile(this.ruleForm.lianxifangshi))){
					this.$utils.msg(`联系方式应输入手机格式`);
					return
				}
				if((!this.ruleForm.zizhirenzheng) && `shangjia` == this.tableName){
					this.$utils.msg(`资质认证不能为空`);
					return
				}
				if(`shangjia` == this.tableName && this.ruleForm.money&&(!this.$validate.isNumber(this.ruleForm.money))){
					this.$utils.msg(`余额应输入数字`);
					return
				}
				if(`shangjia` == this.tableName && this.ruleForm.status&&(!this.$validate.isIntNumer(this.ruleForm.status))){
					this.$utils.msg(`状态应输入整数`);
					return
				}
				await this.$api.register(`${this.tableName}`, this.ruleForm);
				this.$utils.msgBack('注册成功');;
			}
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.register-box{
		padding: 300rpx 24rpx 24rpx 24rpx;
		background: url(http://codegen.caihongy.cn/20250805/78f3e56231c743978b82a555270e9b5f.png) no-repeat center top / cover,#fff;
		width: 100%;
		min-height: 100%;
		height: auto;
	}
</style>
