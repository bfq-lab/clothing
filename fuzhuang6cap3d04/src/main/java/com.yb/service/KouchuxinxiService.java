package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.KouchuxinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.KouchuxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.KouchuxinxiView;


/**
 * 扣除信息
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface KouchuxinxiService extends IService<KouchuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KouchuxinxiVO> selectListVO(QueryWrapper<KouchuxinxiEntity> wrapper);
   	
   	KouchuxinxiVO selectVO(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);
   	
   	List<KouchuxinxiView> selectListView(QueryWrapper<KouchuxinxiEntity> wrapper);
   	
   	KouchuxinxiView selectView(@Param("ew") QueryWrapper<KouchuxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<KouchuxinxiEntity> wrapper);

   	

}

