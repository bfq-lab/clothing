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

import com.yb.entity.KouchuxinxiEntity;
import com.yb.entity.view.KouchuxinxiView;

import com.yb.service.KouchuxinxiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 扣除信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
@RestController
@RequestMapping("/kouchuxinxi")
public class KouchuxinxiController {
    @Autowired
    private KouchuxinxiService kouchuxinxiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KouchuxinxiEntity kouchuxinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			kouchuxinxi.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			kouchuxinxi.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<KouchuxinxiEntity> ew = new QueryWrapper<KouchuxinxiEntity>();


        //查询结果
		PageUtils page = kouchuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kouchuxinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,KouchuxinxiEntity kouchuxinxi,
                @RequestParam(required = false) Double kouchufeiyongstart,
                @RequestParam(required = false) Double kouchufeiyongend,
                @RequestParam(required = false) Double yajinstart,
                @RequestParam(required = false) Double yajinend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date kouchushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date kouchushijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<KouchuxinxiEntity> ew = new QueryWrapper<KouchuxinxiEntity>();
        if(kouchufeiyongstart!=null) ew.ge("kouchufeiyong", kouchufeiyongstart);
        if(kouchufeiyongend!=null) ew.le("kouchufeiyong", kouchufeiyongend);
        if(yajinstart!=null) ew.ge("yajin", yajinstart);
        if(yajinend!=null) ew.le("yajin", yajinend);
        if(kouchushijianstart!=null) ew.ge("kouchushijian", kouchushijianstart);
        if(kouchushijianend!=null) ew.le("kouchushijian", kouchushijianend);

        //查询结果
		PageUtils page = kouchuxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kouchuxinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KouchuxinxiEntity kouchuxinxi){
       	QueryWrapper<KouchuxinxiEntity> ew = new QueryWrapper<KouchuxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kouchuxinxi, "kouchuxinxi"));
        return R.ok().put("data", kouchuxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KouchuxinxiEntity kouchuxinxi){
        QueryWrapper< KouchuxinxiEntity> ew = new QueryWrapper< KouchuxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kouchuxinxi, "kouchuxinxi"));
		KouchuxinxiView kouchuxinxiView =  kouchuxinxiService.selectView(ew);
		return R.ok("查询扣除信息成功").put("data", kouchuxinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KouchuxinxiEntity kouchuxinxi = kouchuxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kouchuxinxi,deSens);
        return R.ok().put("data", kouchuxinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KouchuxinxiEntity kouchuxinxi = kouchuxinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kouchuxinxi,deSens);
        return R.ok().put("data", kouchuxinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KouchuxinxiEntity kouchuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kouchuxinxi);
        kouchuxinxiService.save(kouchuxinxi);
        return R.ok().put("data",kouchuxinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KouchuxinxiEntity kouchuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kouchuxinxi);
        kouchuxinxiService.save(kouchuxinxi);
        return R.ok().put("data",kouchuxinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KouchuxinxiEntity kouchuxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kouchuxinxi);
        //全部更新
        kouchuxinxiService.updateById(kouchuxinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kouchuxinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }









}
