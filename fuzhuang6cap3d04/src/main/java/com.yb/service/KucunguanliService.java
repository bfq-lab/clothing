package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.KucunguanliEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.KucunguanliVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.KucunguanliView;


/**
 * 库存管理
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface KucunguanliService extends IService<KucunguanliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KucunguanliVO> selectListVO(QueryWrapper<KucunguanliEntity> wrapper);
   	
   	KucunguanliVO selectVO(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);
   	
   	List<KucunguanliView> selectListView(QueryWrapper<KucunguanliEntity> wrapper);
   	
   	KucunguanliView selectView(@Param("ew") QueryWrapper<KucunguanliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KucunguanliEntity> wrapper);

   	

}

