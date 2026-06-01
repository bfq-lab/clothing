package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusshanfufuzhuangDao;
import com.yb.entity.DiscusshanfufuzhuangEntity;
import com.yb.service.DiscusshanfufuzhuangService;
import com.yb.entity.vo.DiscusshanfufuzhuangVO;
import com.yb.entity.view.DiscusshanfufuzhuangView;

@Service("discusshanfufuzhuangService")
public class DiscusshanfufuzhuangServiceImpl extends ServiceImpl<DiscusshanfufuzhuangDao, DiscusshanfufuzhuangEntity> implements DiscusshanfufuzhuangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusshanfufuzhuangEntity> page = baseMapper.selectPage(new Query<DiscusshanfufuzhuangEntity>(params).getPage(),new QueryWrapper<DiscusshanfufuzhuangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusshanfufuzhuangEntity> wrapper) {
        Page<DiscusshanfufuzhuangEntity> page = baseMapper.selectPage(new Query<DiscusshanfufuzhuangEntity>(params).getPage(),wrapper);
        Page<DiscusshanfufuzhuangView> pageVo = (Page<DiscusshanfufuzhuangView>)page.convert(DiscusshanfufuzhuangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusshanfufuzhuangVO> selectListVO(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusshanfufuzhuangVO selectVO(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusshanfufuzhuangView> selectListView(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusshanfufuzhuangView selectView(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper) {
        DiscusshanfufuzhuangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusshanfufuzhuangView(entity);
        } else {
            return null;
        }
	}


}
