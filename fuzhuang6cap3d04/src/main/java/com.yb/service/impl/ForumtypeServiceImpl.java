package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ForumtypeDao;
import com.yb.entity.ForumtypeEntity;
import com.yb.service.ForumtypeService;
import com.yb.entity.vo.ForumtypeVO;
import com.yb.entity.view.ForumtypeView;

@Service("forumtypeService")
public class ForumtypeServiceImpl extends ServiceImpl<ForumtypeDao, ForumtypeEntity> implements ForumtypeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ForumtypeEntity> page = baseMapper.selectPage(new Query<ForumtypeEntity>(params).getPage(),new QueryWrapper<ForumtypeEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ForumtypeEntity> wrapper) {
        Page<ForumtypeEntity> page = baseMapper.selectPage(new Query<ForumtypeEntity>(params).getPage(),wrapper);
        Page<ForumtypeView> pageVo = (Page<ForumtypeView>)page.convert(ForumtypeView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ForumtypeVO> selectListVO(QueryWrapper<ForumtypeEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ForumtypeVO selectVO(QueryWrapper<ForumtypeEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ForumtypeView> selectListView(QueryWrapper<ForumtypeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ForumtypeView selectView(QueryWrapper<ForumtypeEntity> wrapper) {
        ForumtypeEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ForumtypeView(entity);
        } else {
            return null;
        }
	}


}
