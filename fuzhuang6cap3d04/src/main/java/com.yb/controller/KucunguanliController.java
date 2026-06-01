package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;

import com.yb.entity.KucunguanliEntity;
import com.yb.entity.view.KucunguanliView;

import com.yb.service.KucunguanliService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 库存管理
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
@RestController
@RequestMapping("/kucunguanli")
public class KucunguanliController {
    @Autowired
    private KucunguanliService kucunguanliService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KucunguanliEntity kucunguanli,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			kucunguanli.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<KucunguanliEntity> ew = new QueryWrapper<KucunguanliEntity>();


        //查询结果
		PageUtils page = kucunguanliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunguanli), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KucunguanliEntity kucunguanli,
                @RequestParam(required = false) Double alllimittimesstart,
                @RequestParam(required = false) Double alllimittimesend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<KucunguanliEntity> ew = new QueryWrapper<KucunguanliEntity>();
        if(alllimittimesstart!=null) ew.ge("alllimittimes", alllimittimesstart);
        if(alllimittimesend!=null) ew.le("alllimittimes", alllimittimesend);

        //查询结果
		PageUtils page = kucunguanliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kucunguanli), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KucunguanliEntity kucunguanli){
       	QueryWrapper<KucunguanliEntity> ew = new QueryWrapper<KucunguanliEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kucunguanli, "kucunguanli"));
        return R.ok().put("data", kucunguanliService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KucunguanliEntity kucunguanli){
        QueryWrapper< KucunguanliEntity> ew = new QueryWrapper< KucunguanliEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kucunguanli, "kucunguanli"));
		KucunguanliView kucunguanliView =  kucunguanliService.selectView(ew);
		return R.ok("查询库存管理成功").put("data", kucunguanliView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KucunguanliEntity kucunguanli = kucunguanliService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kucunguanli,deSens);
        return R.ok().put("data", kucunguanli);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KucunguanliEntity kucunguanli = kucunguanliService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kucunguanli,deSens);
        return R.ok().put("data", kucunguanli);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KucunguanliEntity kucunguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kucunguanli);
        kucunguanliService.save(kucunguanli);
        return R.ok().put("data",kucunguanli.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KucunguanliEntity kucunguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kucunguanli);
        kucunguanliService.save(kucunguanli);
        return R.ok().put("data",kucunguanli.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KucunguanliEntity kucunguanli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kucunguanli);
        //全部更新
        kucunguanliService.updateById(kucunguanli);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kucunguanliService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }









}
