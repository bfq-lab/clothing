package com.yb.dao;

import com.yb.entity.FuzhuangzulinEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.FuzhuangzulinVO;
import com.yb.entity.view.FuzhuangzulinView;


/**
 * 服装租赁
 * 
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface FuzhuangzulinDao extends BaseMapper<FuzhuangzulinEntity> {
	
	List<FuzhuangzulinVO> selectListVO(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);
	
	FuzhuangzulinVO selectVO(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);
	
	List<FuzhuangzulinView> selectListView(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);

	List<FuzhuangzulinView> selectListView(Page page,@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);

	
	FuzhuangzulinView selectView(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);



}
