package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ForumtypeEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ForumtypeVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ForumtypeView;


/**
 * 论坛类型
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface ForumtypeService extends IService<ForumtypeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ForumtypeVO> selectListVO(QueryWrapper<ForumtypeEntity> wrapper);
   	
   	ForumtypeVO selectVO(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);
   	
   	List<ForumtypeView> selectListView(QueryWrapper<ForumtypeEntity> wrapper);
   	
   	ForumtypeView selectView(@Param("ew") QueryWrapper<ForumtypeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ForumtypeEntity> wrapper);

   	

}

