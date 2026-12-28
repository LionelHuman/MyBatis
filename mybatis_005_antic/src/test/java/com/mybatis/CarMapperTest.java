package com.mybatis;

import com.mybatis.mapper.CarMapper;
import com.mybatis.pojo.Car;
import com.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

/**
 * CarMapper测试类
 *
 * @author LionelHuman
 */
public class CarMapperTest {

    @Test
    public void testSelectByCarType() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            List<Car> cars = mapper.selectByCarType("燃油车");
            cars.forEach(System.out::println);

            assertFalse("应能查到燃油车", cars.isEmpty());
            for (Car car : cars) {
                assertEquals("燃油车", car.getCarType());
            }
        }
    }

    @Test
    public void testSelectAllByTableName() {
        try (SqlSession sqlSession = SqlSessionUtil.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            List<Car> cars = mapper.selectAllByTableName("t_car");
            cars.forEach(System.out::println);
            assertFalse("应能查到数据", cars.isEmpty());
        }
    }
}
