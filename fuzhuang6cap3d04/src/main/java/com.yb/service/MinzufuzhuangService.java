package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.MinzufuzhuangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.MinzufuzhuangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.MinzufuzhuangView;


/**
 * 民族服装
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface MinzufuzhuangService extends IService<MinzufuzhuangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MinzufuzhuangVO> selectListVO(QueryWrapper<MinzufuzhuangEntity> wrapper);
   	
   	MinzufuzhuangVO selectVO(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);
   	
   	List<MinzufuzhuangView> selectListView(QueryWrapper<MinzufuzhuangEntity> wrapper);
   	
   	MinzufuzhuangView selectView(@Param("ew") QueryWrapper<MinzufuzhuangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MinzufuzhuangEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<MinzufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<MinzufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<MinzufuzhuangEntity> wrapper);



}

