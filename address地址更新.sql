SET FOREIGN_KEY_CHECKS=0;

-- 更新 address 表收货地址
UPDATE address SET address='杭州市西湖区灵隐街道法云古村18号', name='林清婉', phone='13800030001', isdefault='是' WHERE userid=11;
UPDATE address SET address='苏州市姑苏区平江路绣坊巷26号', name='顾言之', phone='13800030002', isdefault='是' WHERE userid=12;
UPDATE address SET address='南京市秦淮区夫子庙乌衣巷9号', name='沈若棠', phone='13800030003', isdefault='是' WHERE userid=13;
UPDATE address SET address='西安市雁塔区曲江池东路88号', name='周怀瑾', phone='13800030004', isdefault='是' WHERE userid=14;
UPDATE address SET address='杭州市上城区河坊街听雨弄12号', name='许青禾', phone='13800030005', isdefault='是' WHERE userid=15;
UPDATE address SET address='扬州市广陵区东关街清风里6号', name='唐知远', phone='13800030006', isdefault='是' WHERE userid=16;
UPDATE address SET address='绍兴市越城区仓桥直街23号', name='陆星遥', phone='13800030007', isdefault='是' WHERE userid=17;
UPDATE address SET address='无锡市梁溪区南长街映月坊15号', name='谢听雨', phone='13800030008', isdefault='是' WHERE userid=18;

SET FOREIGN_KEY_CHECKS=1;
