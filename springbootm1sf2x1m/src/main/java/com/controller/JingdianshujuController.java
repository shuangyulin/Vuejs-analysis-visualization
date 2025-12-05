package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.Random;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.JingdianshujuEntity;
import com.entity.view.JingdianshujuView;

import com.service.JingdianshujuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * 景点数据
 * 后端接口
 * @author 
 * @email 
 * @date 2024-09-20 17:32:12
 */
@RestController
@RequestMapping("/jingdianshuju")
public class JingdianshujuController {
    @Autowired
    private JingdianshujuService jingdianshujuService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JingdianshujuEntity jingdianshuju,
		HttpServletRequest request){
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();



		PageUtils page = jingdianshujuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdianshuju), params), params));
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JingdianshujuEntity jingdianshuju, 
		HttpServletRequest request){
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();

		PageUtils page = jingdianshujuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdianshuju), params), params));
		
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JingdianshujuEntity jingdianshuju){
       	EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jingdianshuju, "jingdianshuju")); 
        return R.ok().put("data", jingdianshujuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JingdianshujuEntity jingdianshuju){
        EntityWrapper< JingdianshujuEntity> ew = new EntityWrapper< JingdianshujuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jingdianshuju, "jingdianshuju")); 
		JingdianshujuView jingdianshujuView =  jingdianshujuService.selectView(ew);
		return R.ok("查询景点数据成功").put("data", jingdianshujuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JingdianshujuEntity jingdianshuju = jingdianshujuService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(jingdianshuju,deSens);
        return R.ok().put("data", jingdianshuju);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JingdianshujuEntity jingdianshuju = jingdianshujuService.selectById(id);
				Map<String, String> deSens = new HashMap<>();
				DeSensUtil.desensitize(jingdianshuju,deSens);
        return R.ok().put("data", jingdianshuju);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JingdianshujuEntity jingdianshuju, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jingdianshuju);
        jingdianshujuService.insert(jingdianshuju);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JingdianshujuEntity jingdianshuju, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jingdianshuju);
        jingdianshujuService.insert(jingdianshuju);
        return R.ok();
    }

    /**
     * 批量生成数据
     */
    @RequestMapping("/batch/gen")
    public R batch(int recordNum){
        List<JingdianshujuEntity> list = jingdianshujuService.selectList(new EntityWrapper<JingdianshujuEntity>().last("order by rand() limit 50"));
        if(list!=null && list.size()>0 && recordNum>0) {
            List<JingdianshujuEntity> batchList = new ArrayList<JingdianshujuEntity>(recordNum);
            int max = list.size();
            Random random = new Random();
            for(int i=0;i<recordNum;i++) {
                JingdianshujuEntity jingdianshuju = new JingdianshujuEntity();
               jingdianshuju.setJingdianmingcheng(list.get(random.nextInt(max)).getJingdianmingcheng());
               jingdianshuju.setDengji(list.get(random.nextInt(max)).getDengji());
               jingdianshuju.setSuoshushengfen(list.get(random.nextInt(max)).getSuoshushengfen());
               jingdianshuju.setJingdianshuliang(list.get(random.nextInt(max)).getJingdianshuliang());
               jingdianshuju.setSuoshuchengshi(list.get(random.nextInt(max)).getSuoshuchengshi());
               jingdianshuju.setSuoshuquxian(list.get(random.nextInt(max)).getSuoshuquxian());
               jingdianshuju.setDizhi(list.get(random.nextInt(max)).getDizhi());
               jingdianshuju.setDangqiandengjipingdingshijian(list.get(random.nextInt(max)).getDangqiandengjipingdingshijian());
               jingdianshuju.setXiangguanwenjianfabushijian(list.get(random.nextInt(max)).getXiangguanwenjianfabushijian());
               jingdianshuju.setZuobiao(list.get(random.nextInt(max)).getZuobiao());
               jingdianshuju.setZuobiao1(list.get(random.nextInt(max)).getZuobiao1());
               jingdianshuju.setZuobiao2(list.get(random.nextInt(max)).getZuobiao2());
               jingdianshuju.setZuobiao3(list.get(random.nextInt(max)).getZuobiao3());
               jingdianshuju.setZuobiao4(list.get(random.nextInt(max)).getZuobiao4());
               jingdianshuju.setZuobiao5(list.get(random.nextInt(max)).getZuobiao5());
                batchList.add(jingdianshuju);
            }
            jingdianshujuService.insertBatch(batchList);
        }
        return R.ok();
    }




    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JingdianshujuEntity jingdianshuju, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jingdianshuju);
        jingdianshujuService.updateById(jingdianshuju);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jingdianshujuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	





    @RequestMapping("/importExcel")
    public R importExcel(@RequestParam("file") MultipartFile file){
        try {
            //获取输入流
            InputStream inputStream = file.getInputStream();
            //创建读取工作簿
            Workbook workbook = WorkbookFactory.create(inputStream);
            //获取工作表
            Sheet sheet = workbook.getSheetAt(0);
            //获取总行
            int rows=sheet.getPhysicalNumberOfRows();
            if(rows>1){
                //获取单元格
                for (int i = 1; i < rows; i++) {
                    Row row = sheet.getRow(i);
                    JingdianshujuEntity jingdianshujuEntity =new JingdianshujuEntity();
                    jingdianshujuEntity.setId(new Date().getTime());
                    String jingdianmingcheng = CommonUtil.getCellValue(row.getCell(0));
                    jingdianshujuEntity.setJingdianmingcheng(jingdianmingcheng);
                    String dengji = CommonUtil.getCellValue(row.getCell(1));
                    jingdianshujuEntity.setDengji(dengji);
                    String suoshushengfen = CommonUtil.getCellValue(row.getCell(2));
                    jingdianshujuEntity.setSuoshushengfen(suoshushengfen);
                    String jingdianshuliang = CommonUtil.getCellValue(row.getCell(3));
                    jingdianshujuEntity.setJingdianshuliang(Integer.parseInt(jingdianshuliang));
                    String suoshuchengshi = CommonUtil.getCellValue(row.getCell(4));
                    jingdianshujuEntity.setSuoshuchengshi(suoshuchengshi);
                    String suoshuquxian = CommonUtil.getCellValue(row.getCell(5));
                    jingdianshujuEntity.setSuoshuquxian(suoshuquxian);
                    String dizhi = CommonUtil.getCellValue(row.getCell(6));
                    jingdianshujuEntity.setDizhi(dizhi);
                    String dangqiandengjipingdingshijian = CommonUtil.getCellValue(row.getCell(7));
                    jingdianshujuEntity.setDangqiandengjipingdingshijian(dangqiandengjipingdingshijian);
                    String xiangguanwenjianfabushijian = CommonUtil.getCellValue(row.getCell(8));
                    jingdianshujuEntity.setXiangguanwenjianfabushijian(xiangguanwenjianfabushijian);
                    String zuobiao = CommonUtil.getCellValue(row.getCell(9));
                    jingdianshujuEntity.setZuobiao(zuobiao);
                    String zuobiao1 = CommonUtil.getCellValue(row.getCell(10));
                    jingdianshujuEntity.setZuobiao1(zuobiao1);
                    String zuobiao2 = CommonUtil.getCellValue(row.getCell(11));
                    jingdianshujuEntity.setZuobiao2(zuobiao2);
                    String zuobiao3 = CommonUtil.getCellValue(row.getCell(12));
                    jingdianshujuEntity.setZuobiao3(zuobiao3);
                    String zuobiao4 = CommonUtil.getCellValue(row.getCell(13));
                    jingdianshujuEntity.setZuobiao4(zuobiao4);
                    String zuobiao5 = CommonUtil.getCellValue(row.getCell(14));
                    jingdianshujuEntity.setZuobiao5(zuobiao5);
                     
                    //想数据库中添加新对象
                    jingdianshujuService.insert(jingdianshujuEntity);//方法
                }
            }
            inputStream.close();
        } catch (InvalidFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return R.ok("导入成功");
    }


    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        List<Map<String, Object>> result = jingdianshujuService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = jingdianshujuService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        List<Map<String, Object>> result = jingdianshujuService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,@RequestParam String yColumnNameMul,HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = jingdianshujuService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        List<Map<String, Object>> result = jingdianshujuService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,JingdianshujuEntity jingdianshuju, HttpServletRequest request){
        EntityWrapper<JingdianshujuEntity> ew = new EntityWrapper<JingdianshujuEntity>();
        int count = jingdianshujuService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jingdianshuju), params), params));
        return R.ok().put("data", count);
    }



}
