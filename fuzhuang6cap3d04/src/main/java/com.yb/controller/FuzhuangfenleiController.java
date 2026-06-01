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

import com.yb.entity.FuzhuangfenleiEntity;
import com.yb.entity.view.FuzhuangfenleiView;

import com.yb.service.FuzhuangfenleiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 服装分类
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
@RestController
@RequestMapping("/fuzhuangfenlei")
public class FuzhuangfenleiController {
    @Autowired
    private FuzhuangfenleiService fuzhuangfenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FuzhuangfenleiEntity fuzhuangfenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FuzhuangfenleiEntity> ew = new QueryWrapper<FuzhuangfenleiEntity>();


        //查询结果
		PageUtils page = fuzhuangfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuzhuangfenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FuzhuangfenleiEntity fuzhuangfenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<FuzhuangfenleiEntity> ew = new QueryWrapper<FuzhuangfenleiEntity>();

        //查询结果
		PageUtils page = fuzhuangfenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuzhuangfenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FuzhuangfenleiEntity fuzhuangfenlei){
       	QueryWrapper<FuzhuangfenleiEntity> ew = new QueryWrapper<FuzhuangfenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fuzhuangfenlei, "fuzhuangfenlei"));
        return R.ok().put("data", fuzhuangfenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FuzhuangfenleiEntity fuzhuangfenlei){
        QueryWrapper< FuzhuangfenleiEntity> ew = new QueryWrapper< FuzhuangfenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fuzhuangfenlei, "fuzhuangfenlei"));
		FuzhuangfenleiView fuzhuangfenleiView =  fuzhuangfenleiService.selectView(ew);
		return R.ok("查询服装分类成功").put("data", fuzhuangfenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FuzhuangfenleiEntity fuzhuangfenlei = fuzhuangfenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fuzhuangfenlei,deSens);
        return R.ok().put("data", fuzhuangfenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FuzhuangfenleiEntity fuzhuangfenlei = fuzhuangfenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(fuzhuangfenlei,deSens);
        return R.ok().put("data", fuzhuangfenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FuzhuangfenleiEntity fuzhuangfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fuzhuangfenlei);
        fuzhuangfenleiService.save(fuzhuangfenlei);
        return R.ok().put("data",fuzhuangfenlei.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody FuzhuangfenleiEntity fuzhuangfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fuzhuangfenlei);
        fuzhuangfenleiService.save(fuzhuangfenlei);
        return R.ok().put("data",fuzhuangfenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody FuzhuangfenleiEntity fuzhuangfenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fuzhuangfenlei);
        //全部更新
        fuzhuangfenleiService.updateById(fuzhuangfenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        fuzhuangfenleiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }









}
