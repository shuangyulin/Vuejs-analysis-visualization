package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JingdianshujuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JingdianshujuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JingdianshujuView;


/**
 * 景点数据
 *
 * @author 
 * @email 
 * @date 2024-09-20 17:32:12
 */
public interface JingdianshujuService extends IService<JingdianshujuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JingdianshujuVO> selectListVO(Wrapper<JingdianshujuEntity> wrapper);
   	
   	JingdianshujuVO selectVO(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);
   	
   	List<JingdianshujuView> selectListView(Wrapper<JingdianshujuEntity> wrapper);
   	
   	JingdianshujuView selectView(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JingdianshujuEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<JingdianshujuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<JingdianshujuEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<JingdianshujuEntity> wrapper);



}

