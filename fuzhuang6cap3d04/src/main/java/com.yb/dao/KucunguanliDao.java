package com.yb.dao;

import com.yb.entity.KucunguanliEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.KucunguanliVO;
import com.yb.entity.view.KucunguanliView;


/**
 * 库存管理
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface KucunguanliDao extends BaseMapper<KucunguanliEntity> {
	
	List<KucunguanliVO> selectListVO(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);
	
	KucunguanliVO selectVO(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);
	
	List<KucunguanliView> selectListView(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);

	List<KucunguanliView> selectListView(Page page,@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);

	
	KucunguanliView selectView(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);
	

}
