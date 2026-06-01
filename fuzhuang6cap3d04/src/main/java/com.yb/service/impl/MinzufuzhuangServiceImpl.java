package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.MinzufuzhuangDao;
import com.yb.entity.MinzufuzhuangEntity;
import com.yb.service.MinzufuzhuangService;
import com.yb.entity.vo.MinzufuzhuangVO;
import com.yb.entity.view.MinzufuzhuangView;

@Service("minzufuzhuangService")
public class MinzufuzhuangServiceImpl extends ServiceImpl<MinzufuzhuangDao, MinzufuzhuangEntity> implements MinzufuzhuangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<MinzufuzhuangEntity> page = baseMapper.selectPage(new Query<MinzufuzhuangEntity>(params).getPage(),new QueryWrapper<MinzufuzhuangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<MinzufuzhuangEntity> wrapper) {
        Page<MinzufuzhuangEntity> page = baseMapper.selectPage(new Query<MinzufuzhuangEntity>(params).getPage(),wrapper);
        Page<MinzufuzhuangView> pageVo = (Page<MinzufuzhuangView>)page.convert(MinzufuzhuangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<MinzufuzhuangVO> selectListVO(QueryWrapper<MinzufuzhuangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public MinzufuzhuangVO selectVO(QueryWrapper<MinzufuzhuangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<MinzufuzhuangView> selectListView(QueryWrapper<MinzufuzhuangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public MinzufuzhuangView selectView(QueryWrapper<MinzufuzhuangEntity> wrapper) {
        MinzufuzhuangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new MinzufuzhuangView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<MinzufuzhuangEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<MinzufuzhuangEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<MinzufuzhuangEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
