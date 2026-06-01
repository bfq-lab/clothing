package com.yb.dao;

import com.yb.entity.HanfufuzhuangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.HanfufuzhuangVO;
import com.yb.entity.view.HanfufuzhuangView;


/**
 * 汉服服装
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface HanfufuzhuangDao extends BaseMapper<HanfufuzhuangEntity> {
	
	List<HanfufuzhuangVO> selectListVO(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);
	
	HanfufuzhuangVO selectVO(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);
	
	List<HanfufuzhuangView> selectListView(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);

	List<HanfufuzhuangView> selectListView(Page page,@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);

	
	HanfufuzhuangView selectView(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);



}
