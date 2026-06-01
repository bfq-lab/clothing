package com.yb.dao;

import com.yb.entity.DiscussminzufuzhuangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussminzufuzhuangVO;
import com.yb.entity.view.DiscussminzufuzhuangView;


/**
 * 民族服装评论表
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface DiscussminzufuzhuangDao extends BaseMapper<DiscussminzufuzhuangEntity> {
	
	List<DiscussminzufuzhuangVO> selectListVO(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
	
	DiscussminzufuzhuangVO selectVO(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
	
	List<DiscussminzufuzhuangView> selectListView(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);

	List<DiscussminzufuzhuangView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);

	
	DiscussminzufuzhuangView selectView(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
	

}
