package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.FuzhuangzulinEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.FuzhuangzulinVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.FuzhuangzulinView;


/**
 * 服装租赁
 *
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
public interface FuzhuangzulinService extends IService<FuzhuangzulinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FuzhuangzulinVO> selectListVO(QueryWrapper<FuzhuangzulinEntity> wrapper);
   	
   	FuzhuangzulinVO selectVO(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);
   	
   	List<FuzhuangzulinView> selectListView(QueryWrapper<FuzhuangzulinEntity> wrapper);
   	
   	FuzhuangzulinView selectView(@Param("ew") QueryWrapper<FuzhuangzulinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<FuzhuangzulinEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<FuzhuangzulinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<FuzhuangzulinEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<FuzhuangzulinEntity> wrapper);



}

