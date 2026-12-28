package com.mybatis;

import com.mybatis.pojo.Car;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class ConfigurationTest {

    @Test
    public void testEnvironment() throws Exception {
        Car car = new Car();
        car.setCarNum("133");
        car.setBrand("丰田霸道");
        car.setGuidePrice(50.3);
        car.setProduceTime("2020-01-10");
        car.setCarType("燃油车");

        // 一个数据库对应一个SqlSessionFactory对象
        // 两个数据库对应两个SqlSessionFactory对象，以此类推
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();

        // 使用默认数据库（mybatis-config.xml 默认环境是 production）
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder
                .build(Resources.getResourceAsStream("mybatis-config.xml"));
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            int count = sqlSession.insert("insertCar", car);
            System.out.println("插入了几条记录：" + count);
            assertEquals(1, count);
            sqlSession.rollback();
        }

        // 使用指定数据库
        SqlSessionFactory sqlSessionFactory1 = sqlSessionFactoryBuilder
                .build(Resources.getResourceAsStream("mybatis-config.xml"), "production");
        try (SqlSession sqlSession1 = sqlSessionFactory1.openSession(false)) {
            int count1 = sqlSession1.insert("insertCar", car);
            System.out.println("插入了几条记录：" + count1);
            assertEquals(1, count1);
            sqlSession1.rollback();
        }
    }

    @Test
    public void testDataSource() throws Exception {
        Car car = new Car();
        car.setCarNum("133");
        car.setBrand("丰田霸道");
        car.setGuidePrice(50.3);
        car.setProduceTime("2020-01-10");
        car.setCarType("燃油车");

        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder
                .build(Resources.getResourceAsStream("mybatis-config3.xml"));

        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            int count = sqlSession.insert("insertCar", car);
            System.out.println("插入了几条记录：" + count);
            assertEquals(1, count);
            sqlSession.rollback();
        }
    }

    @Test
    public void testProperties() throws Exception {
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder
                .build(Resources.getResourceAsStream("mybatis-config3.xml"));
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            // car_num 可能对应多条记录，用 selectList 而不是 selectOne
            List<Car> cars = sqlSession.selectList("selectCarByCarNum", "104");
            System.out.println(cars);
            assertFalse("应能按车架号查询到记录", cars.isEmpty());
        }
    }
}
