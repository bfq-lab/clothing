package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscusshanfufuzhuangEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscusshanfufuzhuangVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscusshanfufuzhuangView;


/**
 * 汉服服装评论表
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
public interface DiscusshanfufuzhuangService extends IService<DiscusshanfufuzhuangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusshanfufuzhuangVO> selectListVO(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
   	
   	DiscusshanfufuzhuangVO selectVO(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
   	
   	List<DiscusshanfufuzhuangView> selectListView(QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
   	
   	DiscusshanfufuzhuangView selectView(@Param("ew") QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscusshanfufuzhuangEntity> wrapper);

   	

}

