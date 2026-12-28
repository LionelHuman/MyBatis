package com.mybatis;

import com.mybatis.mapper.CarMapper;
import com.mybatis.pojo.Car;
import com.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CarMapperTest {

    @Test
    public void testSelectByMultiConditionWithoutBrand() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            List<Car> cars = mapper.selectByMultiCondition("", 20.0, "燃油车");
            System.out.println(cars);
            assertFalse("应能查到燃油车", cars.isEmpty());
        }
    }

    @Test
    public void testSelectByMultiConditionWithBrand() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            List<Car> cars = mapper.selectByMultiCondition("丰田", 20.0, "燃油车");
            System.out.println(cars);
            assertFalse("应能查到丰田燃油车", cars.isEmpty());
            for (Car car : cars) {
                assertTrue(car.getBrand().contains("丰田"));
            }
        }
    }
}
