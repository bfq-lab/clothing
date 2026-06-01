package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.KucunguanliDao;
import com.yb.entity.KucunguanliEntity;
import com.yb.service.KucunguanliService;
import com.yb.entity.vo.KucunguanliVO;
import com.yb.entity.view.KucunguanliView;

@Service("kucunguanliService")
public class KucunguanliServiceImpl extends ServiceImpl<KucunguanliDao, KucunguanliEntity> implements KucunguanliService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KucunguanliEntity> page = baseMapper.selectPage(new Query<KucunguanliEntity>(params).getPage(),new QueryWrapper<KucunguanliEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KucunguanliEntity> wrapper) {
        Page<KucunguanliEntity> page = baseMapper.selectPage(new Query<KucunguanliEntity>(params).getPage(),wrapper);
        Page<KucunguanliView> pageVo = (Page<KucunguanliView>)page.convert(KucunguanliView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KucunguanliVO> selectListVO(QueryWrapper<KucunguanliEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KucunguanliVO selectVO(QueryWrapper<KucunguanliEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KucunguanliView> selectListView(QueryWrapper<KucunguanliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KucunguanliView selectView(QueryWrapper<KucunguanliEntity> wrapper) {
        KucunguanliEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KucunguanliView(entity);
        } else {
            return null;
        }
	}


}
