<template>
<div :style='{"width":"100%","padding":"30px calc((100% - 1200px)/2) 40px","margin":"0px auto","position":"relative","background":"#fff"}'>
    <el-form
	  :style='{"border":"1px solid #eee","padding":"30px 0","alignItems":"flex-start","flexWrap":"wrap","background":"#fff","display":"flex","width":"100%","position":"relative"}'
      class="add-update-preview"
      ref="ruleForm"
      :model="ruleForm"
      :rules="rules"
      label-width="120px"
    >
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="景点名称" prop="jingdianmingcheng">
            <el-input v-model="ruleForm.jingdianmingcheng" 
                placeholder="景点名称" clearable :disabled=" false  ||ro.jingdianmingcheng"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="等级" prop="dengji">
            <el-input v-model="ruleForm.dengji" 
                placeholder="等级" clearable :disabled=" false  ||ro.dengji"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="所属省份" prop="suoshushengfen">
            <el-input v-model="ruleForm.suoshushengfen" 
                placeholder="所属省份" clearable :disabled=" false  ||ro.suoshushengfen"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="景点数量" prop="jingdianshuliang">
            <el-input v-model.number="ruleForm.jingdianshuliang" 
                placeholder="景点数量" clearable :disabled=" false  ||ro.jingdianshuliang"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="所属城市" prop="suoshuchengshi">
            <el-input v-model="ruleForm.suoshuchengshi" 
                placeholder="所属城市" clearable :disabled=" false  ||ro.suoshuchengshi"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="所属区县" prop="suoshuquxian">
            <el-input v-model="ruleForm.suoshuquxian" 
                placeholder="所属区县" clearable :disabled=" false  ||ro.suoshuquxian"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="地址" prop="dizhi">
            <el-input v-model="ruleForm.dizhi" 
                placeholder="地址" clearable :disabled=" false  ||ro.dizhi"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="当前等级评定时间" prop="dangqiandengjipingdingshijian">
            <el-input v-model="ruleForm.dangqiandengjipingdingshijian" 
                placeholder="当前等级评定时间" clearable :disabled=" false  ||ro.dangqiandengjipingdingshijian"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="相关文件发布时间" prop="xiangguanwenjianfabushijian">
            <el-input v-model="ruleForm.xiangguanwenjianfabushijian" 
                placeholder="相关文件发布时间" clearable :disabled=" false  ||ro.xiangguanwenjianfabushijian"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(GCJ02)Lng" prop="zuobiao">
            <el-input v-model="ruleForm.zuobiao" 
                placeholder="坐标(GCJ02)Lng" clearable :disabled=" false  ||ro.zuobiao"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(GCJ02)Lat" prop="zuobiao1">
            <el-input v-model="ruleForm.zuobiao1" 
                placeholder="坐标(GCJ02)Lat" clearable :disabled=" false  ||ro.zuobiao1"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(BD09)Lng" prop="zuobiao2">
            <el-input v-model="ruleForm.zuobiao2" 
                placeholder="坐标(BD09)Lng" clearable :disabled=" false  ||ro.zuobiao2"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(BD09)Lat" prop="zuobiao3">
            <el-input v-model="ruleForm.zuobiao3" 
                placeholder="坐标(BD09)Lat" clearable :disabled=" false  ||ro.zuobiao3"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(WGS84)Lng" prop="zuobiao4">
            <el-input v-model="ruleForm.zuobiao4" 
                placeholder="坐标(WGS84)Lng" clearable :disabled=" false  ||ro.zuobiao4"></el-input>
          </el-form-item>
          <el-form-item :style='{"width":"100%","padding":"10px","margin":"0 0 10px","background":"none","display":"inline-block"}' label="坐标(WGS84)Lat" prop="zuobiao5">
            <el-input v-model="ruleForm.zuobiao5" 
                placeholder="坐标(WGS84)Lat" clearable :disabled=" false  ||ro.zuobiao5"></el-input>
          </el-form-item>

      <el-form-item :style='{"width":"100%","padding":"0","margin":"0","textAlign":"center"}'>
        <el-button :style='{"border":"0px solid #eccc19","cursor":"pointer","padding":"0","margin":"0 20px 0 0","color":"#fff","borderRadius":"20px","background":"linear-gradient(to right,#f67536,#f64d36),#f64d36","width":"128px","lineHeight":"40px","fontSize":"14px","height":"40px"}'  type="primary" @click="onSubmit">提交</el-button>
        <el-button :style='{"border":"1px solid #ccc","cursor":"pointer","padding":"0","margin":"0","outline":"none","color":"#666","borderRadius":"20px","background":"none","width":"128px","lineHeight":"40px","fontSize":"14px","height":"40px"}' @click="back()">返回</el-button>
      </el-form-item>
    </el-form>
</div>
</template>

<script>
  export default {
    data() {
	  let self = this
      return {
        id: '',
        baseUrl: '',
        ro:{
				jingdianmingcheng : false,
				dengji : false,
				suoshushengfen : false,
				jingdianshuliang : false,
				suoshuchengshi : false,
				suoshuquxian : false,
				dizhi : false,
				dangqiandengjipingdingshijian : false,
				xiangguanwenjianfabushijian : false,
				zuobiao : false,
				zuobiao1 : false,
				zuobiao2 : false,
				zuobiao3 : false,
				zuobiao4 : false,
				zuobiao5 : false,
        },
        type: '',
        userTableName: localStorage.getItem('UserTableName'),
        ruleForm: {
          jingdianmingcheng: '',
          dengji: '',
          suoshushengfen: '',
          jingdianshuliang: '',
          suoshuchengshi: '',
          suoshuquxian: '',
          dizhi: '',
          dangqiandengjipingdingshijian: '',
          xiangguanwenjianfabushijian: '',
          zuobiao: '',
          zuobiao1: '',
          zuobiao2: '',
          zuobiao3: '',
          zuobiao4: '',
          zuobiao5: '',
        },


        rules: {
          jingdianmingcheng: [
          ],
          dengji: [
          ],
          suoshushengfen: [
          ],
          jingdianshuliang: [
            { validator: this.$validate.isIntNumer, trigger: 'blur' },
          ],
          suoshuchengshi: [
          ],
          suoshuquxian: [
          ],
          dizhi: [
          ],
          dangqiandengjipingdingshijian: [
          ],
          xiangguanwenjianfabushijian: [
          ],
          zuobiao: [
          ],
          zuobiao1: [
          ],
          zuobiao2: [
          ],
          zuobiao3: [
          ],
          zuobiao4: [
          ],
          zuobiao5: [
          ],
        },
		centerType: false,
      };
    },
    computed: {



    },
    components: {
    },
    created() {
		if(this.$route.query.centerType){
			this.centerType = true
		}
	  //this.bg();
      let type = this.$route.query.type ? this.$route.query.type : '';
      this.init(type);
      this.baseUrl = this.$config.baseUrl;
    },
    methods: {
      getMakeZero(s) {
          return s < 10 ? '0' + s : s;
      },
      // 下载
      download(file){
        window.open(`${file}`)
      },
      // 初始化
      init(type) {
        this.type = type;
        if(type=='cross'){
          var obj = JSON.parse(localStorage.getItem('crossObj'));
          for (var o in obj){
            if(o=='jingdianmingcheng'){
              this.ruleForm.jingdianmingcheng = obj[o];
              this.ro.jingdianmingcheng = true;
              continue;
            }
            if(o=='dengji'){
              this.ruleForm.dengji = obj[o];
              this.ro.dengji = true;
              continue;
            }
            if(o=='suoshushengfen'){
              this.ruleForm.suoshushengfen = obj[o];
              this.ro.suoshushengfen = true;
              continue;
            }
            if(o=='jingdianshuliang'){
              this.ruleForm.jingdianshuliang = obj[o];
              this.ro.jingdianshuliang = true;
              continue;
            }
            if(o=='suoshuchengshi'){
              this.ruleForm.suoshuchengshi = obj[o];
              this.ro.suoshuchengshi = true;
              continue;
            }
            if(o=='suoshuquxian'){
              this.ruleForm.suoshuquxian = obj[o];
              this.ro.suoshuquxian = true;
              continue;
            }
            if(o=='dizhi'){
              this.ruleForm.dizhi = obj[o];
              this.ro.dizhi = true;
              continue;
            }
            if(o=='dangqiandengjipingdingshijian'){
              this.ruleForm.dangqiandengjipingdingshijian = obj[o];
              this.ro.dangqiandengjipingdingshijian = true;
              continue;
            }
            if(o=='xiangguanwenjianfabushijian'){
              this.ruleForm.xiangguanwenjianfabushijian = obj[o];
              this.ro.xiangguanwenjianfabushijian = true;
              continue;
            }
            if(o=='zuobiao'){
              this.ruleForm.zuobiao = obj[o];
              this.ro.zuobiao = true;
              continue;
            }
            if(o=='zuobiao1'){
              this.ruleForm.zuobiao1 = obj[o];
              this.ro.zuobiao1 = true;
              continue;
            }
            if(o=='zuobiao2'){
              this.ruleForm.zuobiao2 = obj[o];
              this.ro.zuobiao2 = true;
              continue;
            }
            if(o=='zuobiao3'){
              this.ruleForm.zuobiao3 = obj[o];
              this.ro.zuobiao3 = true;
              continue;
            }
            if(o=='zuobiao4'){
              this.ruleForm.zuobiao4 = obj[o];
              this.ro.zuobiao4 = true;
              continue;
            }
            if(o=='zuobiao5'){
              this.ruleForm.zuobiao5 = obj[o];
              this.ro.zuobiao5 = true;
              continue;
            }
          }
        }else if(type=='edit'){
			this.info()
		}
        // 获取用户信息
        this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
          if (res.data.code == 0) {
            var json = res.data.data;
          }
        });

		if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
			localStorage.removeItem('raffleType')
			setTimeout(() => {
				this.onSubmit()
			}, 300)
		}
      },

    // 多级联动参数
      // 多级联动参数
      info() {
        this.$http.get(`jingdianshuju/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
          if (res.data.code == 0) {
            this.ruleForm = res.data.data;
          }
        });
      },
      // 提交
      onSubmit() {
			//更新跨表属性
			var crossuserid;
			var crossrefid;
			var crossoptnum;
			this.$refs["ruleForm"].validate(valid => {
				if(valid) {
					if(this.type=='cross'){
						var statusColumnName = localStorage.getItem('statusColumnName');
						var statusColumnValue = localStorage.getItem('statusColumnValue');
						if(statusColumnName && statusColumnName!='') {
							var obj = JSON.parse(localStorage.getItem('crossObj'));
							if(!statusColumnName.startsWith("[")) {
								for (var o in obj){
									if(o==statusColumnName){
										obj[o] = statusColumnValue;
									}
								}
								var table = localStorage.getItem('crossTable');
								this.$http.post(table+'/update', obj).then(res => {});
							} else {
								crossuserid=Number(localStorage.getItem('frontUserid'));
								crossrefid=obj['id'];
								crossoptnum=localStorage.getItem('statusColumnName');
								crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
							}
						}
					}
					if(crossrefid && crossuserid) {
						this.ruleForm.crossuserid=crossuserid;
						this.ruleForm.crossrefid=crossrefid;
						var params = {
							page: 1,
							limit: 10,
							crossuserid:crossuserid,
							crossrefid:crossrefid,
						}
						this.$http.get('jingdianshuju/list', {
							params: params
						}).then(res => {
							if(res.data.data.total>=crossoptnum) {
								this.$message({
									message: localStorage.getItem('tips'),
									type: 'error',
									duration: 1500,
								});
								return false;
							} else {
								// 跨表计算


								this.$http.post(`jingdianshuju/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(res => {
									if (res.data.code == 0) {
										this.$message({
											message: '操作成功',
											type: 'success',
											duration: 1500,
											onClose: () => {
												this.$router.go(-1);
											}
										});
									} else {
										this.$message({
											message: res.data.msg,
											type: 'error',
											duration: 1500
										});
									}
								});
							}
						});
					} else {


						this.$http.post(`jingdianshuju/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(res => {
							if (res.data.code == 0) {
								this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				}
			});
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		// 返回
		back() {
			this.$router.go(-1);
		},
    }
  };
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.el-date-editor.el-input {
		width: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
	  padding: 0 10px 0 0;
	  color: #666;
	  font-weight: 500;
	  width: 120px;
	  font-size: 14px;
	  line-height: 40px;
	  text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
	  margin-left: 120px;
	}
	
	.add-update-preview .el-input /deep/ .el-input__inner {
	  border: 1px solid #ddd;
	  padding: 0 12px;
	  color: #666;
	  font-size: 14px;
	  border-color: #ddd;
	  border-radius: 0px;
	  box-shadow: 0 0 0px rgba(64, 158, 255, .5);
	  outline: none;
	  background: none;
	  width: auto;
	  border-width: 1px;
	  border-style: solid;
	  min-width: 250px;
	  height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
	  border: 1px solid #ddd;
	  padding: 0 12px;
	  color: #666;
	  font-size: 14px;
	  border-color: #ddd;
	  border-radius: 0px;
	  box-shadow: 0 0 0px rgba(64, 158, 255, .5);
	  outline: none;
	  background: none;
	  width: auto;
	  border-width: 1px;
	  border-style: solid;
	  min-width: 250px;
	  height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	
	.add-update-preview .el-select /deep/ .el-input__inner {
	  border-radius: 0px;
	  padding: 0 10px;
	  color: #666;
	  background: none;
	  width: auto;
	  font-size: 14px;
	  border-color: #ddd;
	  border-width: 1px;
	  border-style: solid;
	  min-width: 250px;
	  height: 40px;
	}
	
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
	  border-radius: 0px;
	  padding: 0 10px 0 30px;
	  color: #666;
	  background: none;
	  width: auto;
	  font-size: 14px;
	  border-color: #ddd;
	  border-width: 1px;
	  border-style: solid;
	  min-width: 250px;
	  height: 40px;
	}
	
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
	  cursor: pointer;
	  color: #999;
	  font-size: 24px;
	  border-color: #ddd;
	  line-height: 80px;
	  border-radius: 2px;
	  background: none;
	  width: 100px;
	  border-width: 1px;
	  border-style: solid;
	  text-align: center;
	  min-width: 150px;
	  height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
	  cursor: pointer;
	  color: #999;
	  font-size: 24px;
	  border-color: #ddd;
	  line-height: 80px;
	  border-radius: 2px;
	  background: none;
	  width: 100px;
	  border-width: 1px;
	  border-style: solid;
	  text-align: center;
	  min-width: 150px;
	  height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
	  cursor: pointer;
	  color: #999;
	  font-size: 24px;
	  border-color: #ddd;
	  line-height: 80px;
	  border-radius: 2px;
	  background: none;
	  width: 100px;
	  border-width: 1px;
	  border-style: solid;
	  text-align: center;
	  min-width: 150px;
	  height: 80px;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
	  border: 1px solid #ddd;
	  border-radius: 0px;
	  padding: 12px;
	  box-shadow: 0 0 0px rgba(64, 158, 255, .5);
	  outline: none;
	  color: #666;
	  background: none;
	  width: 60%;
	  font-size: 14px;
	  height: 120px;
	}
</style>
