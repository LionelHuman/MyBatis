-- mybatis_006_param 用到的表结构和测试数据（本地 mybatis 库）
-- 使用方式：mysql -uroot -p mybatis < db/init.sql

CREATE TABLE IF NOT EXISTS t_student (
    id     BIGINT NOT NULL AUTO_INCREMENT,
    name   VARCHAR(255),
    age    INT,
    height DOUBLE,
    birth  DATE,
    sex    CHAR(1),
    PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- 重复执行时先删掉这两条测试数据，避免重复插入
DELETE FROM t_student WHERE name IN ('张三', '李四') AND birth = '1980-10-12';

INSERT INTO t_student (name, age, height, birth, sex) VALUES
('张三', 45, 1.81, '1980-10-12', '男'),
('李四', 45, 1.79, '1980-10-12', '女');
