package com.yb.dao;

import com.yb.entity.ForumtypeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ForumtypeVO;
import com.yb.entity.view.ForumtypeView;


/**
 * 论坛类型
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface ForumtypeDao extends BaseMapper<ForumtypeEntity> {
	
	List<ForumtypeVO> selectListVO(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);
	
	ForumtypeVO selectVO(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);
	
	List<ForumtypeView> selectListView(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);

	List<ForumtypeView> selectListView(Page page,@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);

	
	ForumtypeView selectView(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);
	

}
