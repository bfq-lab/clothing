package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.SystemintroEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.SystemintroVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.SystemintroView;


/**
 * 系统简介
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface SystemintroService extends IService<SystemintroEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SystemintroVO> selectListVO(QueryWrapper<SystemintroEntity> wrapper);
   	
   	SystemintroVO selectVO(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);
   	
   	List<SystemintroView> selectListView(QueryWrapper<SystemintroEntity> wrapper);
   	
   	SystemintroView selectView(@Param("ew") QueryWrapper<SystemintroEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<SystemintroEntity> wrapper);

   	

}

