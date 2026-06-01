package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.FuzhuangfenleiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.FuzhuangfenleiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.FuzhuangfenleiView;


/**
 * 服装分类
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface FuzhuangfenleiService extends IService<FuzhuangfenleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FuzhuangfenleiVO> selectListVO(QueryWrapper<FuzhuangfenleiEntity> wrapper);
   	
   	FuzhuangfenleiVO selectVO(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);
   	
   	List<FuzhuangfenleiView> selectListView(QueryWrapper<FuzhuangfenleiEntity> wrapper);
   	
   	FuzhuangfenleiView selectView(@Param("ew") QueryWrapper<FuzhuangfenleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<FuzhuangfenleiEntity> wrapper);

   	

}

