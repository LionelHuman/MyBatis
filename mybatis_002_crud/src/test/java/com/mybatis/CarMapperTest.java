package com.mybatis;

import com.mybatis.pojo.Car;
import com.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * 测试MyBatis的CRUD
 *
 * @author Lionel Human
 */
public class CarMapperTest {

    @Test
    public void testInsertCar() {
        Map<String, Object> map = new HashMap<>();
        map.put("k1", "103");
        map.put("k2", "奔驰E300L");
        map.put("k3", 50.3);
        map.put("k4", "2020-10-01");
        map.put("k5", "燃油车");

        // 手动提交：测试结束回滚，避免污染数据库
        try (SqlSession sqlSession = SqlSessionUtil.openSession(false)) {
            int count = sqlSession.insert("insertCar", map);
            assertEquals(1, count);
            sqlSession.rollback();
        }
    }

    @Test
    public void testInsertPojoCar() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession(false)) {
            Car car = new Car(null, "104", "宝马X6", 80.0, "2020-10-01", "燃油车");
            int count = sqlSession.insert("insertCarByPOJO", car);
            assertEquals(1, count);
            sqlSession.rollback();
        }
    }

    @Test
    public void testDeleteByCarNum() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession(false)) {
            // 先插入一条测试数据，保证测试不依赖库里已有的数据
            Car car = new Car(null, "DEL-001", "测试车", 1.0, "2020-01-01", "燃油车");
            sqlSession.insert("insertCarByPOJO", car);

            int count = sqlSession.delete("deleteByCarNum", "DEL-001");
            assertEquals(1, count);
            sqlSession.rollback();
        }
    }

    @Test
    public void testUpdateByCarNum() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession(false)) {
            Car oldCar = new Car(null, "UPD-001", "旧品牌", 10.0, "2020-01-01", "燃油车");
            sqlSession.insert("insertCarByPOJO", oldCar);

            Car newCar = new Car(null, "UPD-001", "新品牌", 20.0, "2025-10-01", "新能源");
            int count = sqlSession.update("updateCarByPOJO", newCar);
            assertTrue("应更新到一条记录", count == 1);
            sqlSession.rollback();
        }
    }
}
