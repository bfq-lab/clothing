package com.yb.dao;

import com.yb.entity.KouchuxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.KouchuxinxiVO;
import com.yb.entity.view.KouchuxinxiView;


/**
 * 扣除信息
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface KouchuxinxiDao extends BaseMapper<KouchuxinxiEntity> {
	
	List<KouchuxinxiVO> selectListVO(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);
	
	KouchuxinxiVO selectVO(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);
	
	List<KouchuxinxiView> selectListView(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);

	List<KouchuxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);

	
	KouchuxinxiView selectView(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);
	

}
