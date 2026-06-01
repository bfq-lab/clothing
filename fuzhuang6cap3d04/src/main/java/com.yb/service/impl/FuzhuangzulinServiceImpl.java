package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.FuzhuangzulinDao;
import com.yb.entity.FuzhuangzulinEntity;
import com.yb.service.FuzhuangzulinService;
import com.yb.entity.vo.FuzhuangzulinVO;
import com.yb.entity.view.FuzhuangzulinView;

@Service("fuzhuangzulinService")
public class FuzhuangzulinServiceImpl extends ServiceImpl<FuzhuangzulinDao, FuzhuangzulinEntity> implements FuzhuangzulinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FuzhuangzulinEntity> page = baseMapper.selectPage(new Query<FuzhuangzulinEntity>(params).getPage(),new QueryWrapper<FuzhuangzulinEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<FuzhuangzulinEntity> wrapper) {
        Page<FuzhuangzulinEntity> page = baseMapper.selectPage(new Query<FuzhuangzulinEntity>(params).getPage(),wrapper);
        Page<FuzhuangzulinView> pageVo = (Page<FuzhuangzulinView>)page.convert(FuzhuangzulinView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<FuzhuangzulinVO> selectListVO(QueryWrapper<FuzhuangzulinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public FuzhuangzulinVO selectVO(QueryWrapper<FuzhuangzulinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<FuzhuangzulinView> selectListView(QueryWrapper<FuzhuangzulinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FuzhuangzulinView selectView(QueryWrapper<FuzhuangzulinEntity> wrapper) {
        FuzhuangzulinEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new FuzhuangzulinView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<FuzhuangzulinEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<FuzhuangzulinEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<FuzhuangzulinEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
