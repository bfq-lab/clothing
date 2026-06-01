package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussminzufuzhuangDao;
import com.yb.entity.DiscussminzufuzhuangEntity;
import com.yb.service.DiscussminzufuzhuangService;
import com.yb.entity.vo.DiscussminzufuzhuangVO;
import com.yb.entity.view.DiscussminzufuzhuangView;

@Service("discussminzufuzhuangService")
public class DiscussminzufuzhuangServiceImpl extends ServiceImpl<DiscussminzufuzhuangDao, DiscussminzufuzhuangEntity> implements DiscussminzufuzhuangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussminzufuzhuangEntity> page = baseMapper.selectPage(new Query<DiscussminzufuzhuangEntity>(params).getPage(),new QueryWrapper<DiscussminzufuzhuangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussminzufuzhuangEntity> wrapper) {
        Page<DiscussminzufuzhuangEntity> page = baseMapper.selectPage(new Query<DiscussminzufuzhuangEntity>(params).getPage(),wrapper);
        Page<DiscussminzufuzhuangView> pageVo = (Page<DiscussminzufuzhuangView>)page.convert(DiscussminzufuzhuangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussminzufuzhuangVO> selectListVO(QueryWrapper<DiscussminzufuzhuangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussminzufuzhuangVO selectVO(QueryWrapper<DiscussminzufuzhuangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussminzufuzhuangView> selectListView(QueryWrapper<DiscussminzufuzhuangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussminzufuzhuangView selectView(QueryWrapper<DiscussminzufuzhuangEntity> wrapper) {
        DiscussminzufuzhuangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussminzufuzhuangView(entity);
        } else {
            return null;
        }
	}


}
