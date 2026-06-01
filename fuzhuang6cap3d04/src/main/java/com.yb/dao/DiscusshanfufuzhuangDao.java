package com.yb.dao;

import com.yb.entity.DiscusshanfufuzhuangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscusshanfufuzhuangVO;
import com.yb.entity.view.DiscusshanfufuzhuangView;


/**
 * 汉服服装评论表
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface DiscusshanfufuzhuangDao extends BaseMapper<DiscusshanfufuzhuangEntity> {
	
	List<DiscusshanfufuzhuangVO> selectListVO(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
	
	DiscusshanfufuzhuangVO selectVO(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
	
	List<DiscusshanfufuzhuangView> selectListView(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);

	List<DiscusshanfufuzhuangView> selectListView(Page page,@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);

	
	DiscusshanfufuzhuangView selectView(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
	

}
