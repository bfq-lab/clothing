SET FOREIGN_KEY_CHECKS=0;

-- 说明：原始初始化数据中的商家账号是 101-108，不是 hf001/mz001。
-- 因此前一版按 hf001/mz001 更新 shangjia 表时，不会命中任何记录。
-- 本文件按原 db 初始化的真实账号进行修正。

UPDATE shangjia SET shangjiamingcheng='华裳汉韵馆' WHERE shangjiazhanghao='101';
UPDATE shangjia SET shangjiamingcheng='云锦曲裾阁' WHERE shangjiazhanghao='102';
UPDATE shangjia SET shangjiamingcheng='霓裳唐风社' WHERE shangjiazhanghao='103';
UPDATE shangjia SET shangjiamingcheng='长安华服局' WHERE shangjiazhanghao='104';
UPDATE shangjia SET shangjiamingcheng='临安宋韵坊' WHERE shangjiazhanghao='105';
UPDATE shangjia SET shangjiamingcheng='锦书马面堂' WHERE shangjiazhanghao='106';
UPDATE shangjia SET shangjiamingcheng='黔绣苗风馆' WHERE shangjiazhanghao='107';
UPDATE shangjia SET shangjiamingcheng='雪域藏袍社' WHERE shangjiazhanghao='108';

SET FOREIGN_KEY_CHECKS=1;
