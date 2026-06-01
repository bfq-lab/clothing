package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.NewstypeDao;
import com.yb.entity.NewstypeEntity;
import com.yb.service.NewstypeService;
import com.yb.entity.vo.NewstypeVO;
import com.yb.entity.view.NewstypeView;

@Service("newstypeService")
public class NewstypeServiceImpl extends ServiceImpl<NewstypeDao, NewstypeEntity> implements NewstypeService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<NewstypeEntity> page = baseMapper.selectPage(new Query<NewstypeEntity>(params).getPage(),new QueryWrapper<NewstypeEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<NewstypeEntity> wrapper) {
        Page<NewstypeEntity> page = baseMapper.selectPage(new Query<NewstypeEntity>(params).getPage(),wrapper);
        Page<NewstypeView> pageVo = (Page<NewstypeView>)page.convert(NewstypeView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<NewstypeVO> selectListVO(QueryWrapper<NewstypeEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public NewstypeVO selectVO(QueryWrapper<NewstypeEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<NewstypeView> selectListView(QueryWrapper<NewstypeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public NewstypeView selectView(QueryWrapper<NewstypeEntity> wrapper) {
        NewstypeEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new NewstypeView(entity);
        } else {
            return null;
        }
	}


}
