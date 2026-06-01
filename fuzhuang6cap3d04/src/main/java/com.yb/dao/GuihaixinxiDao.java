package com.yb.dao;

import com.yb.entity.GuihaixinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.GuihaixinxiVO;
import com.yb.entity.view.GuihaixinxiView;


/**
 * 归还信息
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface GuihaixinxiDao extends BaseMapper<GuihaixinxiEntity> {
	
	List<GuihaixinxiVO> selectListVO(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);
	
	GuihaixinxiVO selectVO(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);
	
	List<GuihaixinxiView> selectListView(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);

	List<GuihaixinxiView> selectListView(Page page,@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);

	
	GuihaixinxiView selectView(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);
	

}
