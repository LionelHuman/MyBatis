package com.mybatis;

import com.mybatis.pojo.Car;
import com.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试MyBatis的CRUD
 * 
 * @author 老杜
 */
public class CarMapperTest {

    @Test
    public void testInsertCar() {
        // 准备数据
        Map<String, Object> map = new HashMap<>();
        map.put("k1", "103");
        map.put("k2", "奔驰E300L");
        map.put("k3", 50.3);
        map.put("k4", "2020-10-01");
        map.put("k5", "燃油车");
        // 获取SqlSession对象
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 执行SQL语句（使用map集合给sql语句传递数据）
        int count = sqlSession.insert("insertCar", map);
        System.out.println("插入了几条记录：" + count);
    }

    @Test
    public void testInsertPojoCar() {
        // 准备数据
        Car car = new Car(null, "104", "宝马X6", 80.0, "2020-10-01", "燃油车");
        // Car car = new Car();
        // car.setCarNum("103");
        // car.setBrand("奔驰C200");
        // car.setGuidePrice(33.23);
        // car.setProduceTime("2020-10-11");
        // car.setCarType("燃油车");
        // 获取SqlSession对象
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 执行SQL语句（使用pojo对象给sql语句传递数据）
        int count = sqlSession.insert("insertCarByPOJO", car);
        System.out.println("插入了几条记录：" + count);
    }

    @Test 
    public void testDeleteByCarNum() {
        // 获取SqlSession对象
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 执行SQL语句（使用pojo对象给sql语句传递数据）
        int count = sqlSession.delete("deleteByCarNum", 10);
        System.out.println("删除了几条记录：" + count);
    }

    @Test 
    public void testUpdateByCarNum() {
        Car car = new Car(null, "104", "特斯拉", 20.0, "2025-10-01", "新能源");
        // 获取SqlSession对象
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 执行SQL语句（使用pojo对象给sql语句传递数据）
        int count = sqlSession.update("updateCarByPOJO", car);
        System.out.println("修改了几条记录：" + count);
    }
}
