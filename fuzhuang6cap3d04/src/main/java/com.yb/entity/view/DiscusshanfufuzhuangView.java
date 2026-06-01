package com.yb.entity.view;

import com.yb.entity.DiscusshanfufuzhuangEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 汉服服装评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
@TableName("discusshanfufuzhuang")
public class DiscusshanfufuzhuangView  extends DiscusshanfufuzhuangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusshanfufuzhuangView(){
	}
 
 	public DiscusshanfufuzhuangView(DiscusshanfufuzhuangEntity discusshanfufuzhuangEntity){
 	try {
			BeanUtils.copyProperties(discusshanfufuzhuangEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
