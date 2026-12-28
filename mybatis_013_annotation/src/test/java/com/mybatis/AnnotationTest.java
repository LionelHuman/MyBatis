package com.mybatis;

import com.mybatis.mapper.CarMapper;
import com.mybatis.pojo.Car;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class AnnotationTest {

    private static SqlSessionFactory buildFactory() throws Exception {
        return new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("mybatis-config.xml"));
    }

    private static Car newCar() {
        return new Car(null, "1112", "卡罗拉", 30.0, "2000-10-10", "燃油车");
    }

    @Test
    public void testInsert() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            Car car = newCar();

            assertEquals(1, mapper.insert(car));
            assertNotNull("应回填自增主键", car.getId());
            sqlSession.rollback();
        }
    }

    @Test
    public void testSelectById() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            Car car = newCar();
            mapper.insert(car);

            Car selected = mapper.selectById(car.getId());
            System.out.println(selected);
            assertNotNull(selected);
            assertEquals("卡罗拉", selected.getBrand());
            assertEquals("1112", selected.getCarNum());
            assertEquals("燃油车", selected.getCarType());

            sqlSession.rollback();
        }
    }

    @Test
    public void testUpdate() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            Car car = newCar();
            mapper.insert(car);

            Car update = new Car(car.getId(), "1112", "凯美瑞", 40.0, "2020-10-10", "新能源");
            assertEquals(1, mapper.update(update));

            Car selected = mapper.selectById(car.getId());
            assertEquals("凯美瑞", selected.getBrand());
            assertEquals("新能源", selected.getCarType());

            sqlSession.rollback();
        }
    }

    @Test
    public void testDelete() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);
            Car car = newCar();
            mapper.insert(car);

            assertEquals(1, mapper.deleteById(car.getId()));
            assertNull(mapper.selectById(car.getId()));

            sqlSession.rollback();
        }
    }
}
