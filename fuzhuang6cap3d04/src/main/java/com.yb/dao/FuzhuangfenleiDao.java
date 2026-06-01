package com.yb.dao;

import com.yb.entity.FuzhuangfenleiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.FuzhuangfenleiVO;
import com.yb.entity.view.FuzhuangfenleiView;


/**
 * 服装分类
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface FuzhuangfenleiDao extends BaseMapper<FuzhuangfenleiEntity> {
	
	List<FuzhuangfenleiVO> selectListVO(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);
	
	FuzhuangfenleiVO selectVO(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);
	
	List<FuzhuangfenleiView> selectListView(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);

	List<FuzhuangfenleiView> selectListView(Page page,@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);

	
	FuzhuangfenleiView selectView(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);
	

}
