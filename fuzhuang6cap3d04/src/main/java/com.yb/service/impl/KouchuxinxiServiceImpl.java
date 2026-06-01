package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.KouchuxinxiDao;
import com.yb.entity.KouchuxinxiEntity;
import com.yb.service.KouchuxinxiService;
import com.yb.entity.vo.KouchuxinxiVO;
import com.yb.entity.view.KouchuxinxiView;

@Service("kouchuxinxiService")
public class KouchuxinxiServiceImpl extends ServiceImpl<KouchuxinxiDao, KouchuxinxiEntity> implements KouchuxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KouchuxinxiEntity> page = baseMapper.selectPage(new Query<KouchuxinxiEntity>(params).getPage(),new QueryWrapper<KouchuxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KouchuxinxiEntity> wrapper) {
        Page<KouchuxinxiEntity> page = baseMapper.selectPage(new Query<KouchuxinxiEntity>(params).getPage(),wrapper);
        Page<KouchuxinxiView> pageVo = (Page<KouchuxinxiView>)page.convert(KouchuxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KouchuxinxiVO> selectListVO(QueryWrapper<KouchuxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KouchuxinxiVO selectVO(QueryWrapper<KouchuxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KouchuxinxiView> selectListView(QueryWrapper<KouchuxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KouchuxinxiView selectView(QueryWrapper<KouchuxinxiEntity> wrapper) {
        KouchuxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KouchuxinxiView(entity);
        } else {
            return null;
        }
	}


}
