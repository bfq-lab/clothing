package com.yb.entity.view;

import com.yb.entity.DiscussminzufuzhuangEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 民族服装评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
@TableName("discussminzufuzhuang")
public class DiscussminzufuzhuangView  extends DiscussminzufuzhuangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussminzufuzhuangView(){
	}
 
 	public DiscussminzufuzhuangView(DiscussminzufuzhuangEntity discussminzufuzhuangEntity){
 	try {
			BeanUtils.copyProperties(discussminzufuzhuangEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
