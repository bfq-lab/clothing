package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.GuihaixinxiDao;
import com.yb.entity.GuihaixinxiEntity;
import com.yb.service.GuihaixinxiService;
import com.yb.entity.vo.GuihaixinxiVO;
import com.yb.entity.view.GuihaixinxiView;

@Service("guihaixinxiService")
public class GuihaixinxiServiceImpl extends ServiceImpl<GuihaixinxiDao, GuihaixinxiEntity> implements GuihaixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GuihaixinxiEntity> page = baseMapper.selectPage(new Query<GuihaixinxiEntity>(params).getPage(),new QueryWrapper<GuihaixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<GuihaixinxiEntity> wrapper) {
        Page<GuihaixinxiEntity> page = baseMapper.selectPage(new Query<GuihaixinxiEntity>(params).getPage(),wrapper);
        Page<GuihaixinxiView> pageVo = (Page<GuihaixinxiView>)page.convert(GuihaixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<GuihaixinxiVO> selectListVO(QueryWrapper<GuihaixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public GuihaixinxiVO selectVO(QueryWrapper<GuihaixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<GuihaixinxiView> selectListView(QueryWrapper<GuihaixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GuihaixinxiView selectView(QueryWrapper<GuihaixinxiEntity> wrapper) {
        GuihaixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new GuihaixinxiView(entity);
        } else {
            return null;
        }
	}


}
