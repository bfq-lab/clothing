package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.HanfufuzhuangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.HanfufuzhuangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.HanfufuzhuangView;


/**
 * 汉服服装
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface HanfufuzhuangService extends IService<HanfufuzhuangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HanfufuzhuangVO> selectListVO(QueryWrapper<HanfufuzhuangEntity> wrapper);
   	
   	HanfufuzhuangVO selectVO(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);
   	
   	List<HanfufuzhuangView> selectListView(QueryWrapper<HanfufuzhuangEntity> wrapper);
   	
   	HanfufuzhuangView selectView(@Param("ew") QueryWrapper<HanfufuzhuangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<HanfufuzhuangEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<HanfufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<HanfufuzhuangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<HanfufuzhuangEntity> wrapper);



}

