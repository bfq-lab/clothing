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

import com.yb.entity.DiscussminzufuzhuangEntity;
import com.yb.entity.view.DiscussminzufuzhuangView;

import com.yb.service.DiscussminzufuzhuangService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 民族服装评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2025-11-17 21:22:10
 */
@RestController
@RequestMapping("/discussminzufuzhuang")
public class DiscussminzufuzhuangController {
    @Autowired
    private DiscussminzufuzhuangService discussminzufuzhuangService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussminzufuzhuangEntity discussminzufuzhuang,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussminzufuzhuangEntity> ew = new QueryWrapper<DiscussminzufuzhuangEntity>();


        //查询结果
		PageUtils page = discussminzufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussminzufuzhuang), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiscussminzufuzhuangEntity discussminzufuzhuang,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double istopstart,
                @RequestParam(required = false) Double istopend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiscussminzufuzhuangEntity> ew = new QueryWrapper<DiscussminzufuzhuangEntity>();
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(istopstart!=null) ew.ge("istop", istopstart);
        if(istopend!=null) ew.le("istop", istopend);

        //查询结果
		PageUtils page = discussminzufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussminzufuzhuang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussminzufuzhuangEntity discussminzufuzhuang){
       	QueryWrapper<DiscussminzufuzhuangEntity> ew = new QueryWrapper<DiscussminzufuzhuangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussminzufuzhuang, "discussminzufuzhuang"));
        return R.ok().put("data", discussminzufuzhuangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussminzufuzhuangEntity discussminzufuzhuang){
        QueryWrapper< DiscussminzufuzhuangEntity> ew = new QueryWrapper< DiscussminzufuzhuangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussminzufuzhuang, "discussminzufuzhuang"));
		DiscussminzufuzhuangView discussminzufuzhuangView =  discussminzufuzhuangService.selectView(ew);
		return R.ok("查询民族服装评论表成功").put("data", discussminzufuzhuangView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussminzufuzhuangEntity discussminzufuzhuang = discussminzufuzhuangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussminzufuzhuang,deSens);
        return R.ok().put("data", discussminzufuzhuang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussminzufuzhuangEntity discussminzufuzhuang = discussminzufuzhuangService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(discussminzufuzhuang,deSens);
        return R.ok().put("data", discussminzufuzhuang);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussminzufuzhuangEntity discussminzufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussminzufuzhuang);
        discussminzufuzhuangService.save(discussminzufuzhuang);
        return R.ok().put("data",discussminzufuzhuang.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussminzufuzhuangEntity discussminzufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussminzufuzhuang);
        discussminzufuzhuangService.save(discussminzufuzhuang);
        return R.ok().put("data",discussminzufuzhuang.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussminzufuzhuangEntity discussminzufuzhuang = discussminzufuzhuangService.getOne(new QueryWrapper<DiscussminzufuzhuangEntity>().eq("", username));
        return R.ok().put("data", discussminzufuzhuang);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussminzufuzhuangEntity discussminzufuzhuang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussminzufuzhuang);
        //全部更新
        discussminzufuzhuangService.updateById(discussminzufuzhuang);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussminzufuzhuangService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }

	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussminzufuzhuangEntity discussminzufuzhuang, HttpServletRequest request,String pre){
        QueryWrapper<DiscussminzufuzhuangEntity> ew = new QueryWrapper<DiscussminzufuzhuangEntity>();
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

		PageUtils page = discussminzufuzhuangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussminzufuzhuang), params), params));
        return R.ok().put("data", page);
    }








}
