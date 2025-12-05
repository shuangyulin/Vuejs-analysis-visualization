package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.JingdianshujuDao;
import com.entity.JingdianshujuEntity;
import com.service.JingdianshujuService;
import com.entity.vo.JingdianshujuVO;
import com.entity.view.JingdianshujuView;

@Service("jingdianshujuService")
public class JingdianshujuServiceImpl extends ServiceImpl<JingdianshujuDao, JingdianshujuEntity> implements JingdianshujuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JingdianshujuEntity> page = this.selectPage(
                new Query<JingdianshujuEntity>(params).getPage(),
                new EntityWrapper<JingdianshujuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JingdianshujuEntity> wrapper) {
		  Page<JingdianshujuView> page =new Query<JingdianshujuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JingdianshujuVO> selectListVO(Wrapper<JingdianshujuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JingdianshujuVO selectVO(Wrapper<JingdianshujuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JingdianshujuView> selectListView(Wrapper<JingdianshujuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JingdianshujuView selectView(Wrapper<JingdianshujuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<JingdianshujuEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<JingdianshujuEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<JingdianshujuEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
