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

import com.yb.entity.DiscusshanfufuzhuangEntity;
import com.yb.entity.view.DiscusshanfufuzhuangView;

import com.yb.service.DiscusshanfufuzhuangService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 汉服服装评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
@RestController
@RequestMapping("/discusshanfufuzhuang")
public class DiscusshanfufuzhuangController {
    @Autowired
    private DiscusshanfufuzhuangService discusshanfufuzhuangService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscusshanfufuzhuangEntity discusshanfufuzhuang,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscusshanfufuzhuangEntity> ew = new QueryWrapper<DiscusshanfufuzhuangEntity>();


        //查询结果
		PageUtils page = discusshanfufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshanfufuzhuang), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscusshanfufuzhuangEntity discusshanfufuzhuang,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscusshanfufuzhuangEntity> ew = new QueryWrapper<DiscusshanfufuzhuangEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discusshanfufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshanfufuzhuang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscusshanfufuzhuangEntity discusshanfufuzhuang){
       	QueryWrapper<DiscusshanfufuzhuangEntity> ew = new QueryWrapper<DiscusshanfufuzhuangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discusshanfufuzhuang, "discusshanfufuzhuang"));
        return R.ok().put("data", discusshanfufuzhuangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscusshanfufuzhuangEntity discusshanfufuzhuang){
        QueryWrapper< DiscusshanfufuzhuangEntity> ew = new QueryWrapper< DiscusshanfufuzhuangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discusshanfufuzhuang, "discusshanfufuzhuang"));
		DiscusshanfufuzhuangView discusshanfufuzhuangView =  discusshanfufuzhuangService.selectView(ew);
		return R.ok("查询汉服服装评论表成功").put("data", discusshanfufuzhuangView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscusshanfufuzhuangEntity discusshanfufuzhuang = discusshanfufuzhuangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusshanfufuzhuang,deSens);
        return R.ok().put("data", discusshanfufuzhuang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscusshanfufuzhuangEntity discusshanfufuzhuang = discusshanfufuzhuangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discusshanfufuzhuang,deSens);
        return R.ok().put("data", discusshanfufuzhuang);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscusshanfufuzhuangEntity discusshanfufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusshanfufuzhuang);
        discusshanfufuzhuangService.save(discusshanfufuzhuang);
        return R.ok().put("data",discusshanfufuzhuang.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscusshanfufuzhuangEntity discusshanfufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusshanfufuzhuang);
        discusshanfufuzhuangService.save(discusshanfufuzhuang);
        return R.ok().put("data",discusshanfufuzhuang.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscusshanfufuzhuangEntity discusshanfufuzhuang = discusshanfufuzhuangService.getOne(new QueryWrapper<DiscusshanfufuzhuangEntity>().eq("", username));
        return R.ok().put("data", discusshanfufuzhuang);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscusshanfufuzhuangEntity discusshanfufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discusshanfufuzhuang);
        //全部更新
        discusshanfufuzhuangService.updateById(discusshanfufuzhuang);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discusshanfufuzhuangService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscusshanfufuzhuangEntity discusshanfufuzhuang, HttpServletRequest request,String pre){
        QueryWrapper<DiscusshanfufuzhuangEntity> ew = new QueryWrapper<DiscusshanfufuzhuangEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = discusshanfufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discusshanfufuzhuang), params), params));
        return R.ok().put("data", page);
    }








}
