package com.yb.dao;

import com.yb.entity.SystemintroEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.SystemintroVO;
import com.yb.entity.view.SystemintroView;


/**
 * 系统简介
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface SystemintroDao extends BaseMapper<SystemintroEntity> {
	
	List<SystemintroVO> selectListVO(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);
	
	SystemintroVO selectVO(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);
	
	List<SystemintroView> selectListView(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);

	List<SystemintroView> selectListView(Page page,@Param("ew") QueryWrapper<SystemintroEntity> wrapper);

	
	SystemintroView selectView(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);
	

}
