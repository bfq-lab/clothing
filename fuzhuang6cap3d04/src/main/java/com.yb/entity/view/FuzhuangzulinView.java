package com.yb.entity.view;

import com.yb.entity.FuzhuangzulinEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 服装租赁
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
@TableName("fuzhuangzulin")
public class FuzhuangzulinView  extends FuzhuangzulinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public FuzhuangzulinView(){
	}
 
 	public FuzhuangzulinView(FuzhuangzulinEntity fuzhuangzulinEntity){
 	try {
			BeanUtils.copyProperties(fuzhuangzulinEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
