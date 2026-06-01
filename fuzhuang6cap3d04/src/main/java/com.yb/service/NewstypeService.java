package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.NewstypeEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.NewstypeVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.NewstypeView;


/**
 * 资讯分类
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
public interface NewstypeService extends IService<NewstypeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<NewstypeVO> selectListVO(QueryWrapper<NewstypeEntity> wrapper);
   	
   	NewstypeVO selectVO(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);
   	
   	List<NewstypeView> selectListView(QueryWrapper<NewstypeEntity> wrapper);
   	
   	NewstypeView selectView(@Param("ew") QueryWrapper<NewstypeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<NewstypeEntity> wrapper);

   	

}

