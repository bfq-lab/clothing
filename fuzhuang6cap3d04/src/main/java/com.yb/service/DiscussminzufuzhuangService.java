package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussminzufuzhuangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussminzufuzhuangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussminzufuzhuangView;


/**
 * 民族服装评论表
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface DiscussminzufuzhuangService extends IService<DiscussminzufuzhuangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussminzufuzhuangVO> selectListVO(QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
   	
   	DiscussminzufuzhuangVO selectVO(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
   	
   	List<DiscussminzufuzhuangView> selectListView(QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
   	
   	DiscussminzufuzhuangView selectView(@Param("ew") QueryWrapper<DiscussminzufuzhuangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussminzufuzhuangEntity> wrapper);

   	

}

