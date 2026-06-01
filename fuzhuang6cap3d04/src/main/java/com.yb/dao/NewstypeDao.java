package com.yb.dao;

import com.yb.entity.NewstypeEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.NewstypeVO;
import com.yb.entity.view.NewstypeView;


/**
 * 资讯分类
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface NewstypeDao extends BaseMapper<NewstypeEntity> {
	
	List<NewstypeVO> selectListVO(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);
	
	NewstypeVO selectVO(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);
	
	List<NewstypeView> selectListView(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);

	List<NewstypeView> selectListView(Page page,@Param("ew") QueryWrapper<NewstypeEntity> wrapper);

	
	NewstypeView selectView(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);
	

}
