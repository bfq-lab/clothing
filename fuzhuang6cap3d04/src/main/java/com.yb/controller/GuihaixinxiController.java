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

import com.yb.entity.GuihaixinxiEntity;
import com.yb.entity.view.GuihaixinxiView;

import com.yb.service.GuihaixinxiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 归还信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:08
 */
@RestController
@RequestMapping("/guihaixinxi")
public class GuihaixinxiController {
    @Autowired
    private GuihaixinxiService guihaixinxiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GuihaixinxiEntity guihaixinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("shangjia")) {
			guihaixinxi.setShangjiazhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			guihaixinxi.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<GuihaixinxiEntity> ew = new QueryWrapper<GuihaixinxiEntity>();


        //查询结果
		PageUtils page = guihaixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guihaixinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,GuihaixinxiEntity guihaixinxi,
                @RequestParam(required = false) Double yajinstart,
                @RequestParam(required = false) Double yajinend,
                @RequestParam(required = false) Double kouchufeiyongstart,
                @RequestParam(required = false) Double kouchufeiyongend,
                @RequestParam(required = false) Double moneystart,
                @RequestParam(required = false) Double moneyend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<GuihaixinxiEntity> ew = new QueryWrapper<GuihaixinxiEntity>();
        if(yajinstart!=null) ew.ge("yajin", yajinstart);
        if(yajinend!=null) ew.le("yajin", yajinend);
        if(kouchufeiyongstart!=null) ew.ge("kouchufeiyong", kouchufeiyongstart);
        if(kouchufeiyongend!=null) ew.le("kouchufeiyong", kouchufeiyongend);
        if(moneystart!=null) ew.ge("money", moneystart);
        if(moneyend!=null) ew.le("money", moneyend);

        //查询结果
		PageUtils page = guihaixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, guihaixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GuihaixinxiEntity guihaixinxi){
       	QueryWrapper<GuihaixinxiEntity> ew = new QueryWrapper<GuihaixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( guihaixinxi, "guihaixinxi"));
        return R.ok().put("data", guihaixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GuihaixinxiEntity guihaixinxi){
        QueryWrapper< GuihaixinxiEntity> ew = new QueryWrapper< GuihaixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( guihaixinxi, "guihaixinxi"));
		GuihaixinxiView guihaixinxiView =  guihaixinxiService.selectView(ew);
		return R.ok("查询归还信息成功").put("data", guihaixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GuihaixinxiEntity guihaixinxi = guihaixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(guihaixinxi,deSens);
        return R.ok().put("data", guihaixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GuihaixinxiEntity guihaixinxi = guihaixinxiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(guihaixinxi,deSens);
        return R.ok().put("data", guihaixinxi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GuihaixinxiEntity guihaixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guihaixinxi);
        guihaixinxiService.save(guihaixinxi);
        return R.ok().put("data",guihaixinxi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GuihaixinxiEntity guihaixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guihaixinxi);
        guihaixinxiService.save(guihaixinxi);
        return R.ok().put("data",guihaixinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GuihaixinxiEntity guihaixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(guihaixinxi);
        //全部更新
        guihaixinxiService.updateById(guihaixinxi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        guihaixinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }









}
