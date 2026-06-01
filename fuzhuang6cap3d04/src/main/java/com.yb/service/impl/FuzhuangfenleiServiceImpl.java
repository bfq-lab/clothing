package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.FuzhuangfenleiDao;
import com.yb.entity.FuzhuangfenleiEntity;
import com.yb.service.FuzhuangfenleiService;
import com.yb.entity.vo.FuzhuangfenleiVO;
import com.yb.entity.view.FuzhuangfenleiView;

@Service("fuzhuangfenleiService")
public class FuzhuangfenleiServiceImpl extends ServiceImpl<FuzhuangfenleiDao, FuzhuangfenleiEntity> implements FuzhuangfenleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FuzhuangfenleiEntity> page = baseMapper.selectPage(new Query<FuzhuangfenleiEntity>(params).getPage(),new QueryWrapper<FuzhuangfenleiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<FuzhuangfenleiEntity> wrapper) {
        Page<FuzhuangfenleiEntity> page = baseMapper.selectPage(new Query<FuzhuangfenleiEntity>(params).getPage(),wrapper);
        Page<FuzhuangfenleiView> pageVo = (Page<FuzhuangfenleiView>)page.convert(FuzhuangfenleiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<FuzhuangfenleiVO> selectListVO(QueryWrapper<FuzhuangfenleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FuzhuangfenleiVO selectVO(QueryWrapper<FuzhuangfenleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FuzhuangfenleiView> selectListView(QueryWrapper<FuzhuangfenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FuzhuangfenleiView selectView(QueryWrapper<FuzhuangfenleiEntity> wrapper) {
        FuzhuangfenleiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new FuzhuangfenleiView(entity);
        } else {
            return null;
        }
	}


}
