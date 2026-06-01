  <template>
	<mescroll-uni @init="mescrollInit" :up="upOption" :down="downOption" @down="downCallback" @up="upCallback" @scroll="scrollChange">
		<view class="content">
			<view :style='{"minHeight":"100%","width":"100%","padding":"0 0 240rpx 0","position":"relative","background":"#ffffff","height":"auto"}'>
				<view class="cu-bar bg-white search" :style='{"width":"100%","padding":"20rpx 24rpx 20rpx 24rpx","background":"#ffffff","display":"flex","height":"auto"}'>
					<view v-if="queryChange(['用户', '管理员', '商家'])" :style='{"margin":"0 12rpx","flex":"1","position":"relative"}' class="search-form round">
						<text class="icon iconfont icon-fangdajing07" :style='{"color":" #999999","left":"0px","textAlign":"center","width":"80rpx","fontSize":"40rpx","lineHeight":"80rpx","position":"absolute"}'></text>
						<input placeholder-style="color: #333333" :style='{"border":"0","padding":"12rpx 20rpx 12rpx 80rpx","color":"#333333","borderRadius":"40rpx","background":"#f5f5f5","width":"100%","lineHeight":"56rpx","fontSize":"28rpx","height":"80rpx"}' v-model="searchForm.fuzhuangmingcheng" type="text" placeholder="服装名称" ></input>
					</view>
					<button :style='{"border":"0","padding":"0px","margin":"0","color":"#333","borderRadius":"40rpx","background":"#fad44b","width":"136rpx","lineHeight":"80rpx","fontSize":"28rpx","height":"80rpx"}' @tap="search" class="cu-btn shadow-blur round">搜索</button>
				</view>
			

				<view :style='{"width":"80%","margin":"20rpx 10% 20rpx 10%","flexWrap":"wrap","justifyContent":"center","display":"flex"}'>
					<view @click="sortClick('price')" :style='{"border":"0","padding":"0 12rpx 0 12rpx","margin":"0 8rpx 0 0","outline":"0","borderRadius":"8rpx","background":"none","display":"flex"}'>
						<text :style='{"color":"#333333","lineHeight":"48rpx","fontSize":"24rpx"}'>价格</text>
						<text v-if="listSort!='price'" class="icon iconfont icon-xiaoliang17" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='price'&&listOrder=='asc'" class="icon iconfont icon-xiaoliang17" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='price'&&listOrder=='desc'" class="icon iconfont icon-xiaoliang17" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
					</view>
					<view @click="sortClick('addtime')" :style='{"border":"0","padding":"0 12rpx 0 12rpx","margin":"0 8rpx 0 0","outline":"0","borderRadius":"8rpx","background":"none","display":"flex"}'>
						<text :style='{"color":"#333333","lineHeight":"48rpx","fontSize":"24rpx"}'>按日期</text>
						<text v-if="listSort!='addtime'" class="icon iconfont icon-shijian21" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='addtime'&&listOrder=='asc'" class="icon iconfont icon-shijian21" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
						<text v-else-if="listSort=='addtime'&&listOrder=='desc'" class="icon iconfont icon-shijian21" :style='{"margin":"0 0 0 4rpx","lineHeight":"48rpx","fontSize":"24rpx","color":"#333333"}'></text>
					</view>
				</view>
				<view :style='{"alignContent":"flex-start","alignItems":"flex-start","flexWrap":"wrap","background":"#ffffff","display":"flex","width":"100%","height":"auto"}'>
					<scroll-view scroll-y="true" class="category-two" :style='{"minHeight":"100vh","width":"200rpx","margin":"0 0px 0 0","background":"#f9f9f9","height":"100%"}'>
						<view :class='categoryName === item.fuzhuangfenlei ? "active" : ""' class="tab" v-for="(item,index) in categoryList" :key="index" @tap="categoryClick(item.fuzhuangfenlei)">{{item.fuzhuangfenlei}}</view>
					</scroll-view>
					<!-- 样式2 -->
					<view class="list" :style='{"width":"auto","padding":"24rpx","margin":"0","flex":"1","height":"auto"}'>
						<view @tap="onDetailTap(product)" class="listm flex flex-between" :style='{"padding":"8rpx","boxShadow":"0px 0px 12rpx #cccccc","margin":"0 0 30rpx 0","borderColor":"#eeeeee","alignItems":"center","display":"flex","alignContent":"center","borderRadius":"20rpx","flexWrap":"wrap","borderWidth":"0px","width":"100%","borderStyle":"solid","height":"auto"}' v-for="(product,index) in list" :key="index">
							<image :style='{"width":"220rpx","objectFit":"cover","borderRadius":"12rpx","display":"block","height":"240rpx"}' mode="aspectFill" class="listmpic" v-if="preHttp(product.tupian)" :src="product.tupian.split(',')[0]"></image>
							<image :style='{"width":"220rpx","objectFit":"cover","borderRadius":"12rpx","display":"block","height":"240rpx"}' mode="aspectFill" class="listmpic" v-else :src="product.tupian?baseUrl+product.tupian.split(',')[0]:''"></image>

							<view class="listmr" :style='{"padding":"0 20rpx 0 20rpx","margin":"0","flexWrap":"wrap","flex":"1","display":"flex","width":"auto","height":"auto"}'>
								<view class="col3 f30 elip mb15" :style='{"padding":"0","margin":"0","overflow":"hidden","whiteSpace":"nowrap","color":"#444444","width":"100%","lineHeight":"1.8","fontSize":"30rpx","textOverflow":"ellipsis","fontWeight":"500"}'>{{product.fuzhuangmingcheng}}</view>
								<view class="col3 f30 elip mb15" :style='{"padding":"0","margin":"0","overflow":"hidden","whiteSpace":"nowrap","color":"#444444","width":"100%","lineHeight":"1.8","fontSize":"30rpx","textOverflow":"ellipsis","fontWeight":"500"}'>{{product.fuzhuangfenlei}}</view>
								<view class="col3 f30 elip mb15" :style='{"padding":"0","margin":"0","overflow":"hidden","whiteSpace":"nowrap","color":"#444444","width":"100%","lineHeight":"1.8","fontSize":"30rpx","textOverflow":"ellipsis","fontWeight":"500"}'>售价:{{product.price}}</view>
								<view class="col3 f30 elip mb15" :style='{"padding":"0","margin":"0","overflow":"hidden","whiteSpace":"nowrap","color":"#444444","width":"100%","lineHeight":"1.8","fontSize":"30rpx","textOverflow":"ellipsis","fontWeight":"500"}'>租金/天:{{product.zujin}}</view>
								<view class="colb f24 lh35" :style='{"padding":"0 10rpx 0 0","margin":"0","color":"#ff541e","textAlign":"left","width":"100%","lineHeight":"48rpx","fontSize":"32rpx","order":"11"}'>￥{{product.price}}</view>
								<view :style='{"padding":"0 10rpx 0 0","order":"5"}'>
									<text class="icon iconfont icon-shijian21" :style='{"margin":"0 0px 0 0","lineHeight":"50rpx","fontSize":"24rpx","color":"#999999"}'></text>
									<text :style='{"color":"#999999","lineHeight":"50rpx","fontSize":"24rpx"}'>{{product.addtime.split(' ')[0].replace(/\-/g,'-')}}</text>
								</view>
								<view :style='{"padding":"0 10rpx 0 0","order":"4"}'>
									<text class="icon iconfont icon-geren16" :style='{"margin":"0","lineHeight":"50rpx","fontSize":"24rpx","color":"#999999"}'></text>
									<text :style='{"color":"#999999","lineHeight":"50rpx","fontSize":"24rpx"}'>{{product.shangjiazhanghao}}</text>
								</view>
								<view :style='{"padding":"0 10rpx 0 0","display":"inline-block","order":"2"}'>
									<text class="icon iconfont icon-shoucang10" :style='{"margin":"0 0px 0 0","lineHeight":"50rpx","fontSize":"24rpx","color":"#999999"}'></text>
									<text :style='{"color":"#999999","lineHeight":"50rpx","fontSize":"24rpx"}'>{{product.storeupnum}}</text>
								</view>
							</view>
							<!-- #ifdef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx 8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('hanfufuzhuang','修改')) || (!userid && isAuthFront('hanfufuzhuang','修改'))" @tap.stop.proevent="onUpdate" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}'>修改</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('hanfufuzhuang','删除')) || (!userid && isAuthFront('hanfufuzhuang','删除'))" @tap.stop.proevent="onDelete" :data-row="product">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}'>删除</text>
								</view>
							</view>
							<!-- #endif -->
							<!-- #ifndef MP-WEIXIN -->
							<view :style='{"width":"100%","padding":"8rpx 20rpx 8rpx 20rpx","justifyContent":"space-between","display":"flex","height":"auto"}'>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('hanfufuzhuang','修改')) || (!userid && isAuthFront('hanfufuzhuang','修改'))" @tap.stop.proevent="onUpdateTap(product)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}' class="cuIcon-edit"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}'>修改</text>
								</view>
								<view :style='{"display":"flex"}' v-if="(userid && isAuth('hanfufuzhuang','删除')) || (!userid && isAuthFront('hanfufuzhuang','删除'))" @tap.stop.proevent="onDeleteTap(product.id)">
									<text :style='{"margin":"0 8rpx 0 0","fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}' class="cuIcon-delete"></text>
									<text :style='{"fontSize":"28rpx","lineHeight":"1","color":"#666666","display":"inline-block"}'>删除</text>
								</view>
							</view>
							<!-- #endif -->
						</view>
					</view>
			
			
			


			
			
			
			
				</view>
				<button :style='{"border":"0","boxShadow":"0 2rpx 12rpx #00000030","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","justifyContent":"center","outline":"none","borderRadius":"100%","top":"120rpx","left":"8rpx","background":"#ffaa33","width":"84rpx","lineHeight":"84rpx","fontSize":"28rpx","position":"absolute","height":"84rpx","zIndex":"999"}' class="add-btn" @click="screenBoxShow=true">筛</button>
				<button :style='{"border":"0","boxShadow":"0 2rpx 12rpx #999999","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","right":"20rpx","justifyContent":"center","outline":"none","borderRadius":"100%","top":"120rpx","background":"#EF7061","width":"84rpx","lineHeight":"84rpx","fontSize":"28rpx","position":"absolute","height":"84rpx","zIndex":"999"}' v-if="userid && isAuth('hanfufuzhuang','新增')" class="add-btn" @click="onAddTap()">新增</button>
				<button :style='{"border":"0","boxShadow":"0 2rpx 12rpx #999999","whiteSpace":"nowrap","color":"#fff","alignItems":"center","display":"flex","right":"20rpx","justifyContent":"center","outline":"none","borderRadius":"100%","top":"120rpx","background":"#EF7061","width":"84rpx","lineHeight":"84rpx","fontSize":"28rpx","position":"absolute","height":"84rpx","zIndex":"999"}' v-if="!userid && isAuthFront('hanfufuzhuang','新增')" class="add-btn" @click="onAddTap()">新增</button>
				<button :style='{"border":"0","boxShadow":"0 2rpx 12rpx #999999","whiteSpace":"nowrap","color":"#fff","alignItems":"center","bottom":"128rpx","display":"flex","justifyContent":"center","outline":"none","borderRadius":"100%","left":"8rpx","background":"#ffaa33","width":"84rpx","lineHeight":"84rpx","fontSize":"28rpx","position":"absolute","height":"84rpx","zIndex":"999"}' v-if="staticType" class="statics-btn" @click="staticClick()">
					统
				</button>
				<view :style='{"top":"0","left":"0","background":"#00000030","width":"100%","position":"absolute","height":"100%","zIndex":"665"}' v-if="screenBoxShow" @click="screenBoxShow=false"></view>
				<view class="screenBox" :class="screenBoxShow?'screenBoxActive':''">
					<view v-if="queryChange(['用户', '管理员', '商家'])" :style='{"width":"100%","padding":"20rpx 0 20rpx 0","alignItems":"center","justifyContent":"space-around","display":"flex"}'>
						<view :style='{"width":"18%","padding":"0 0 0 20rpx","fontSize":"24rpx"}'>颜色</view>
						<input :style='{"border":"0","width":"80%","padding":"0 20rpx 0 20rpx","borderRadius":"40rpx","background":"#fff","height":"60rpx"}' placeholder="请输入颜色" v-model="searchForm.yanse">
					</view>
					<view v-if="queryChange(['用户', '管理员', '商家'])" :style='{"width":"100%","padding":"20rpx 0 20rpx 0","alignItems":"center","justifyContent":"space-around","display":"flex"}'>
						<view :style='{"width":"18%","padding":"0 0 0 20rpx","fontSize":"24rpx"}'>适用场景</view>
						<input :style='{"border":"0","width":"80%","padding":"0 20rpx 0 20rpx","borderRadius":"40rpx","background":"#fff","height":"60rpx"}' placeholder="请输入适用场景" v-model="searchForm.shiyongchangjing">
					</view>
					<view  :style='{"width":"100%","padding":"20rpx 0 20rpx 0"}'>
						<view :style='{"width":"100%","padding":"0 0 20rpx 20rpx","fontSize":"24rpx"}'>售价区间</view>
						<view :style='{"width":"100%","alignItems":"center","flexWrap":"wrap","justifyContent":"center","display":"flex"}'>
							<input :style='{"border":"0","borderRadius":"40rpx","textAlign":"center","background":"#fff","width":"40%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.pricestart" placeholder="请输入开始售价">
							<view :style='{"padding":"0 10rpx","fontSize":"20rpx"}'>-</view>
							<input :style='{"border":"0","borderRadius":"40rpx","textAlign":"center","background":"#fff","width":"40%","lineHeight":"60rpx","height":"60rpx"}' v-model="searchForm.priceend" placeholder="请输入结束售价">
						</view>
					</view>
					<view :style='{"width":"100%","padding":"40rpx 0 0","alignItems":"center","justifyContent":"space-around","display":"flex"}'>
						<div :style='{"width":"30%","lineHeight":"60rpx","color":"#888","textAlign":"center","background":"#fff","height":"60rpx"}' @click="screenReset">重置</div>
						<div :style='{"width":"30%","lineHeight":"60rpx","color":"#fff","textAlign":"center","background":"#138bff","height":"60rpx"}' @click="search">搜索</div>
					</view>
				</view>
			</view>
		</view>
		<view v-if="scrollTop>200" @tap="scrollTopClick" :style='{"boxShadow":"0 8rpx 16rpx rgba(0,0,0,.3)","borderRadius":"50%","textAlign":"center","bottom":"20%","background":"#ff000030","width":"60rpx","lineHeight":"60rpx","position":"fixed","right":"20rpx","height":"60rpx","zIndex":"11"}'>
			<span class="icon iconfont icon-jiantou07" :style='{"color":"#fff"}'></span>
		</view>
	</mescroll-uni>
</template>

<script>
	export default {
		data() {
			return {
				btnColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
				priceColor: ['#409eff','#67c23a','#909399','#e6a23c','#f56c6c','#356c6c','#351c6c','#f093a9','#a7c23a','#104eff','#10441f','#a21233','#503319'],
				list: [],
				lists: [],
                userid: '',
				mescroll: null, //mescroll实例对象
				downOption: {
					auto: false //是否在初始化后,自动执行下拉回调callback; 默认true
				},
				upOption: {
					noMoreSize: 5, //如果列表已无数据,可设置列表的总数量要大于半页才显示无更多数据;避免列表数据过少(比如只有一条数据),显示无更多数据会不好看; 默认5
					textNoMore: '~ 没有更多了 ~',
					onScroll: true,
					toTop: false
				},
				hasNext: true,
				searchForm:{
					fuzhuangmingcheng: '',
					yanse: '',
					shiyongchangjing: '',
					pricestart: '',
					priceend: '',
				},
				categoryList:[],
				categoryName :'全部',
				CustomBar: '0',
				listSort: 'id',
				listOrder: 'desc',
				screenBoxShow: false,
				scrollTop: 0,
				staticType: false,
				chartData1: {},
				opts1: {},
			};
		},
		watch: {
		},
		mounted() {
		},
		computed: {
			baseUrl() {
				return this.$assetUrl();
			},
			username() {
				return uni.getStorageSync("nickname")
			},
			role() {
				return uni.getStorageSync("appRole")
			},
		},
		onUnload() {
			uni.removeStorageSync("useridTag");
		},
		async onShow() {
			if(uni.getStorageSync("useridTag")==1){
				this.userid=uni.getStorageSync("useridTag");
				if(
					this.isAuth('hanfufuzhuang','汉服库存统计')
				) {
					this.staticType = true
				}else {
					this.staticType = false
				}
				let remindRes = null
				let urlalllimittimes = 'hanfufuzhuang/remind/alllimittimes/1';
				urlalllimittimes+=`?remindend=10`,

				urlalllimittimes+=`&remindstart=0`,
				remindRes = await this.$api.getPublic(urlalllimittimes)
				if(remindRes.count>0) {
					var name = remindRes.data.join(',')
					await uni.showModal({
						title: `${remindRes.count}条库存预警`,
						content: `库存不足，请及时补货，包含：${name}`,
						showCancel: false
					})
				}
			} else {
				this.userid = "";
				if(
					this.isAuthFront('hanfufuzhuang','汉服库存统计')
				) {
					this.staticType = true
				}else {
					this.staticType = false
				}
			}
			this.btnColor = this.btnColor.sort(()=> {
				return (0.5-Math.random());
			});
			this.priceColor = this.priceColor.sort(()=> {
				return (0.5-Math.random());
			});
			let res = {};
			if(this.userid) {
				res = await this.$api.page('fuzhuangfenlei', {page:1,limit:100});
			} else {
				res = await this.$api.list('fuzhuangfenlei', {page:1,limit:100});
			}
			res.data.list.splice(0,0,{id:0,fuzhuangfenlei:'全部'})
			this.categoryList = res.data.list;
			this.hasNext = true
			// 重新加载数据
			if (this.mescroll) this.mescroll.resetUpScroll()
			this.$forceUpdate()
		},
		async onLoad(options) {
			this.hasNext = true
			// 重新加载数据
			// if (this.mescroll) this.mescroll.resetUpScroll()
		},
		components: {
		},
		methods: {
			queryChange(arr){
				for(let x in arr) {
					if(arr[x] == this.role) {
						return true
					}
				}
				return false
			},
			scrollChange(e){
				this.scrollTop = e.scrollTop
			},
			scrollTopClick(){
				uni.pageScrollTo({
					scrollTop: 0
				})
			},
			screenReset(){
				this.searchForm = {}
				this.search()
				this.$forceUpdate()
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
			cloneData(data) {
				return JSON.parse(JSON.stringify(data));
			},
			sortClick(type){
				if(this.listSort==type){
					if(this.listOrder == 'desc'){
						this.listOrder = 'asc'
					}else{
						this.listOrder = 'desc'
					}
				}else{
					this.listSort = type
					this.listOrder = 'desc'
				}
				this.search()
			},
            priceChange(price) {
                return Number(price).toFixed(2);
            },
            preHttp(str) {
                return str && str.substr(0,4)=='http';
            },
			//类别搜索
			categoryClick(categoryName){
				this.categoryName = categoryName;
				this.mescroll.resetUpScroll();
			},
			// mescroll组件初始化的回调,可获取到mescroll对象
			mescrollInit(mescroll) {
				this.mescroll = mescroll;
			},
			/*下拉刷新的回调 */
			downCallback(mescroll) {
				this.hasNext = true
				// 重置分页参数页数为1
				mescroll.resetUpScroll()
			},
			/*上拉加载的回调: mescroll携带page的参数, 其中num:当前页 从1开始, size:每页数据条数,默认10 */
			async upCallback(mescroll) {
				let params = {
					page: mescroll.num,
					limit: mescroll.size,
				}
				if(!this.userid) {
					params.onshelves = 1
				}
				params['sort'] = this.listSort;
				params['order'] = this.listOrder;

				if(this.categoryName!='全部'){
					params.fuzhuangfenlei = '%' + this.categoryName + '%'
				}
				if(this.searchForm.fuzhuangmingcheng){
					params['fuzhuangmingcheng'] = '%' + this.searchForm.fuzhuangmingcheng + '%'
				}
				if(this.searchForm.yanse){
					params['yanse'] = '%' + this.searchForm.yanse + '%'
				}
				if(this.searchForm.shiyongchangjing){
					params['shiyongchangjing'] = '%' + this.searchForm.shiyongchangjing + '%'
				}
				if(this.searchForm.price){
					params['price'] = '%' + this.searchForm.price + '%'
				}
				let user = uni.getStorageSync("appUserid")?JSON.parse(uni.getStorageSync('userSession')):{}
                let res = {}
                if(this.userid) {
                    res = await this.$api.page(`hanfufuzhuang`, params);
                } else {
                    res = await this.$api.list(`hanfufuzhuang`, params);
                }

				// 如果是第一页数据置空
				if (mescroll.num == 1) this.list = [];
				this.list = this.list.concat(res.data.list);
				this.$forceUpdate()
				
				let length = Math.ceil(this.list.length/6)
				let arr = [];
				for (let i = 0; i<length; i++){
					arr[i] = this.list.slice(i*6, (i+1)*6)
				}
				this.lists = arr
				if (res.data.list.length == 0) this.hasNext = false;
				mescroll.endSuccess(mescroll.size, this.hasNext);
			},
			// 详情
			onDetailTap(item) {
                uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./detail?id=${item.id}&userid=`+this.userid)
			},
			onUpdate(e){
				this.onUpdateTap(e.currentTarget.dataset.row)
			},
			// 修改
			onUpdateTap(row){
				uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./add-or-update?id=${row.id}`)
			},
			// 添加
			onAddTap(){
                uni.setStorageSync("useridTag",this.userid);
				this.$utils.jump(`./add-or-update`)
			},
			onDelete(e){
				this.onDeleteTap(e.currentTarget.dataset.row.id)
			},
			onDeleteTap(id){
				var _this = this;
				uni.showModal({
					title: '提示',
					content: '是否确认删除',
					success: async function(res) {
						if (res.confirm) {
							await _this.$api.del('hanfufuzhuang', JSON.stringify([id]));
							let obj = await _this.$api.list('storeup',{
								page: 1,
								limit: 100,
								tablename: 'hanfufuzhuang',
								refid: id,
							})
							if(obj.data.list.length){
								let arr = []
								for(let x in obj.data.list){
									arr.push(obj.data.list[x].id)
								}
								await _this.$api.del('storeup',JSON.stringify(arr))
							}
							_this.$utils.msg('删除成功');
							_this.hasNext = true
							// 重置分页参数页数为1
							_this.search()
						}
					}
				});
			},
			// 搜索
			async search(){
				this.mescroll.num = 1
				let searchForm = {
					page: this.mescroll.num,
					limit: this.mescroll.size,
				}
				if(!this.userid) {
					searchForm.onshelves = 1
				}
				searchForm['sort'] = this.listSort;
				searchForm['order'] = this.listOrder;

				if(this.searchForm.fuzhuangmingcheng){
					searchForm['fuzhuangmingcheng'] = '%' + this.searchForm.fuzhuangmingcheng + '%'
				}
				if(this.categoryName!='全部'){
					searchForm.fuzhuangfenlei = '%' + this.categoryName + '%'
				}
				if(this.searchForm.yanse){
					searchForm['yanse'] = '%' + this.searchForm.yanse + '%'
				}
				if(this.searchForm.shiyongchangjing){
					searchForm['shiyongchangjing'] = '%' + this.searchForm.shiyongchangjing + '%'
				}
				if(this.searchForm.pricestart){
					searchForm['pricestart'] = this.searchForm.pricestart
				}
				if(this.searchForm.priceend){
					searchForm['priceend'] = this.searchForm.priceend
				}
				let res = {};
				if(this.userid) {
					res = await this.$api.page(`hanfufuzhuang`, searchForm);
				} else {
					res = await this.$api.list(`hanfufuzhuang`, searchForm);
				}
				// 如果是第一页数据置空
				if (this.mescroll.num == 1) this.list = [];
				this.list = this.list.concat(res.data.list);
				
				let length = Math.ceil(this.list.length/6)
				let arr = [];
				for (let i = 0; i<length; i++){
					arr[i] = this.list.slice(i*6, (i+1)*6)
				}
				this.lists = arr
				if (res.data.list.length == 0) this.hasNext = false;
				this.mescroll.endSuccess(this.mescroll.size, this.hasNext);
				this.screenBoxShow = false
			},
			staticClick() {
				this.$utils.jump(`./add-or-update?showType=2&userid=` + this.userid)
			},
		}
	};
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.category-two .tab {
		cursor: pointer;
		padding: 0;
		color: #7b7b7b;
		background: none;
		display: inline-block;
		width: 100%;
		font-size: 30rpx;
		line-height: 80rpx;
		text-align: center;
	}
	
	.category-two .tab.active {
		cursor: pointer;
		padding: 0;
		color: #7b7b7b;
		background: #ffffff;
		display: inline-block;
		width: 100%;
		font-size: 30rpx;
		line-height: 80rpx;
		text-align: center;
	}
	.screenBox {
		padding: 20rpx 0 20rpx 0;
		transform: translate3d(100%, 0, 0);
		z-index: 666;
		top: 0;
		background: #a7cff9;
		width: 80%;
		position: absolute;
		right: 0;
		transition: transform .3s;
		height: 100%;
		.screenTab {
			border-radius: 40rpx;
			margin: 10rpx 0 10rpx 0;
			background: #fff;
			width: 31%;
			line-height: 72rpx;
			text-align: center;
		}
		.screenTabActive {
			border-radius: 40rpx;
			margin: 10rpx 0 10rpx 0;
			background: #138bff;
			width: 31%;
			line-height: 72rpx;
			text-align: center;
		}
	}
	.screenBoxActive {
		transform: translate3d(0, 0, 0);
	}
</style>
