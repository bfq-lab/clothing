package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.HanfufuzhuangDao;
import com.yb.entity.HanfufuzhuangEntity;
import com.yb.service.HanfufuzhuangService;
import com.yb.entity.vo.HanfufuzhuangVO;
import com.yb.entity.view.HanfufuzhuangView;

@Service("hanfufuzhuangService")
public class HanfufuzhuangServiceImpl extends ServiceImpl<HanfufuzhuangDao, HanfufuzhuangEntity> implements HanfufuzhuangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HanfufuzhuangEntity> page = baseMapper.selectPage(new Query<HanfufuzhuangEntity>(params).getPage(),new QueryWrapper<HanfufuzhuangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<HanfufuzhuangEntity> wrapper) {
        Page<HanfufuzhuangEntity> page = baseMapper.selectPage(new Query<HanfufuzhuangEntity>(params).getPage(),wrapper);
        Page<HanfufuzhuangView> pageVo = (Page<HanfufuzhuangView>)page.convert(HanfufuzhuangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<HanfufuzhuangVO> selectListVO(QueryWrapper<HanfufuzhuangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HanfufuzhuangVO selectVO(QueryWrapper<HanfufuzhuangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HanfufuzhuangView> selectListView(QueryWrapper<HanfufuzhuangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HanfufuzhuangView selectView(QueryWrapper<HanfufuzhuangEntity> wrapper) {
        HanfufuzhuangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new HanfufuzhuangView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<HanfufuzhuangEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<HanfufuzhuangEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<HanfufuzhuangEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
