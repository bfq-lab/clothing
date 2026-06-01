package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.GuihaixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.GuihaixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.GuihaixinxiView;


/**
 * 归还信息
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface GuihaixinxiService extends IService<GuihaixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GuihaixinxiVO> selectListVO(QueryWrapper<GuihaixinxiEntity> wrapper);
   	
   	GuihaixinxiVO selectVO(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);
   	
   	List<GuihaixinxiView> selectListView(QueryWrapper<GuihaixinxiEntity> wrapper);
   	
   	GuihaixinxiView selectView(@Param("ew") QueryWrapper<GuihaixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<GuihaixinxiEntity> wrapper);

   	

}

