package com.dao;

import com.entity.JingdianshujuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JingdianshujuVO;
import com.entity.view.JingdianshujuView;


/**
 * 景点数据
 * 
 * @author 
 * @email 
 * @date 2024-09-20 17:32:12
 */
public interface JingdianshujuDao extends BaseMapper<JingdianshujuEntity> {
	
	List<JingdianshujuVO> selectListVO(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);
	
	JingdianshujuVO selectVO(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);
	
	List<JingdianshujuView> selectListView(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);

	List<JingdianshujuView> selectListView(Pagination page,@Param("ew") Wrapper<JingdianshujuEntity> wrapper);

	
	JingdianshujuView selectView(@Param("ew") Wrapper<JingdianshujuEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JingdianshujuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JingdianshujuEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JingdianshujuEntity> wrapper);



}
