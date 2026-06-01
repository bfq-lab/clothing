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

import com.yb.entity.ForumtypeEntity;
import com.yb.entity.view.ForumtypeView;

import com.yb.service.ForumtypeService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 论坛类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:09
 */
@RestController
@RequestMapping("/forumtype")
public class ForumtypeController {
    @Autowired
    private ForumtypeService forumtypeService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ForumtypeEntity forumtype,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ForumtypeEntity> ew = new QueryWrapper<ForumtypeEntity>();


        //查询结果
		PageUtils page = forumtypeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, forumtype), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ForumtypeEntity forumtype,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ForumtypeEntity> ew = new QueryWrapper<ForumtypeEntity>();

        //查询结果
		PageUtils page = forumtypeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, forumtype), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ForumtypeEntity forumtype){
       	QueryWrapper<ForumtypeEntity> ew = new QueryWrapper<ForumtypeEntity>();
      	ew.allEq(MPUtil.allEQMapPre( forumtype, "forumtype"));
        return R.ok().put("data", forumtypeService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ForumtypeEntity forumtype){
        QueryWrapper< ForumtypeEntity> ew = new QueryWrapper< ForumtypeEntity>();
 		ew.allEq(MPUtil.allEQMapPre( forumtype, "forumtype"));
		ForumtypeView forumtypeView =  forumtypeService.selectView(ew);
		return R.ok("查询论坛类型成功").put("data", forumtypeView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ForumtypeEntity forumtype = forumtypeService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(forumtype,deSens);
        return R.ok().put("data", forumtype);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ForumtypeEntity forumtype = forumtypeService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(forumtype,deSens);
        return R.ok().put("data", forumtype);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ForumtypeEntity forumtype, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forumtype);
        forumtypeService.save(forumtype);
        return R.ok().put("data",forumtype.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ForumtypeEntity forumtype, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forumtype);
        forumtypeService.save(forumtype);
        return R.ok().put("data",forumtype.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ForumtypeEntity forumtype, HttpServletRequest request){
        //ValidatorUtils.validateEntity(forumtype);
        //全部更新
        forumtypeService.updateById(forumtype);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        forumtypeService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }









}
