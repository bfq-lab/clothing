<template>
	<view>
		<view class="cu-chat" v-if="showType==1">
			<view v-bind:key="index" v-html="logistics">
			</view>
		</view>
		<view class="cu-chat" v-if="showType==2">
			<xia-editor ref="logistics" 
				:style='{"minHeight":"300rpx","border":"0px solid #ffaa3380","padding":"0px","color":"#666","width":"100%","fontSize":"28rpx","height":"auto"}'
				v-model="logForm.logistics" placeholder="物流信息"
				@editorChange="logisticsChange"></xia-editor>
			<view :style='{"width":"100%","justifyContent":"space-between","display":"flex","height":"auto"}' class="btn" >
				<button :style='{"border":"0","padding":"0px","margin":"0","color":"#333","borderRadius":"100rpx","background":"#ffdb03","width":"48%","lineHeight":"96rpx","fontSize":"30rpx","height":"96rpx"}' @tap="onSubmitTap" class="bg-red">提交</button>
			</view>
		</view>
	</view>
</template>

<script>
	import xiaEditor from '@/components/xia-editor/xia-editor';
	export default {
		data() {
			return {
				logistics: '',
				showType: 1,
				logForm: {}
			};
		},
		components: {
			xiaEditor
		},
		async onLoad(options) {
			if (options.id) {
				if(options.showType) {
					this.showType = options.showType
				}
				let res = await this.$api.info(`orders`, options.id);
				if(this.showType == 1) {
					this.logistics = res.data.logistics;
				}else {
					this.logForm = res.data
				}
				
			}
		},
		onUnload() {
		},
		methods: {
			logisticsChange(e) {
				this.logForm.logistics = e
			},
			async onSubmitTap() {
				await this.$api.update('orders',this.logForm)
				this.$utils.msgBack('更新成功')
			},
		}
	}
</script>

<style>
	page {
		padding-bottom: 100upx;
	}
</style>
