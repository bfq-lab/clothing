package com.yb.dao;

import com.yb.entity.MinzufuzhuangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.MinzufuzhuangVO;
import com.yb.entity.view.MinzufuzhuangView;


/**
 * 民族服装
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface MinzufuzhuangDao extends BaseMapper<MinzufuzhuangEntity> {
	
	List<MinzufuzhuangVO> selectListVO(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);
	
	MinzufuzhuangVO selectVO(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);
	
	List<MinzufuzhuangView> selectListView(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);

	List<MinzufuzhuangView> selectListView(Page page,@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);

	
	MinzufuzhuangView selectView(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);



}
