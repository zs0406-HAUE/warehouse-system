-- ============================================
-- 启动时执行的幂等表结构升级脚本
-- 作用：为 product 表补齐商品编码字段（code）及唯一索引，并回填历史数据编码
-- 说明：所有语句均可重复执行，不会影响已有数据
-- ============================================

-- 1. 若 code 列不存在则新增（放在 id 之后）
SET @col_exists := (SELECT COUNT(*) FROM information_schema.COLUMNS
                    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'product' AND COLUMN_NAME = 'code');
SET @ddl_col := IF(@col_exists = 0,
                   'ALTER TABLE product ADD COLUMN code VARCHAR(50) NULL COMMENT ''商品编码'' AFTER id',
                   'SELECT 1');
PREPARE stmt_col FROM @ddl_col;
EXECUTE stmt_col;
DEALLOCATE PREPARE stmt_col;

-- 2. 若唯一索引不存在则新增
SET @idx_exists := (SELECT COUNT(*) FROM information_schema.STATISTICS
                    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'product' AND INDEX_NAME = 'uk_product_code');
SET @ddl_idx := IF(@idx_exists = 0,
                   'ALTER TABLE product ADD UNIQUE KEY uk_product_code (code)',
                   'SELECT 1');
PREPARE stmt_idx FROM @ddl_idx;
EXECUTE stmt_idx;
DEALLOCATE PREPARE stmt_idx;

-- 3. 修正因脚本编码问题把已知分类误编码为 QT-* 的历史数据（置空后由下一步重新生成）
UPDATE product SET code = NULL
WHERE code LIKE 'QT-%'
  AND category IN ('数码电子', '数码配件', '存储设备', '办公用品', '办公家具',
                   '食品饮料', '日用百货', '服装鞋帽', '图书文具', '清洁用品');

-- 4. 回填历史商品编码：分类前缀 + 前缀内三位序号（仅处理 code 为空的行）
--    按“前缀”分区而不是按分类分区，避免多个未知分类共用 QT 前缀时序号重复
UPDATE product p
JOIN (
    SELECT id,
           CONCAT(prefix, '-', LPAD(ROW_NUMBER() OVER (PARTITION BY prefix ORDER BY id), 3, '0')) AS new_code
    FROM (
        SELECT id,
               CASE category
                   WHEN '数码电子' THEN 'SM'
                   WHEN '数码配件' THEN 'SP'
                   WHEN '存储设备' THEN 'CC'
                   WHEN '办公用品' THEN 'BG'
                   WHEN '办公家具' THEN 'JJ'
                   WHEN '食品饮料' THEN 'SY'
                   WHEN '日用百货' THEN 'RB'
                   WHEN '服装鞋帽' THEN 'FZ'
                   WHEN '图书文具' THEN 'TS'
                   WHEN '清洁用品' THEN 'QJ'
                   ELSE 'QT'
               END AS prefix
        FROM product
    ) x
) t ON p.id = t.id
SET p.code = t.new_code
WHERE p.code IS NULL OR p.code = '';
