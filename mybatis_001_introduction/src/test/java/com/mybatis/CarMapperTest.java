package com.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarMapperTest {

    @Test
    public void testInsertCar() throws Exception {
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder.build(Resources.getResourceAsStream("mybatis-config.xml"));

        // 手动提交：测试结束回滚，避免每次测试都往数据库插入重复数据
        try (SqlSession sqlSession = sqlSessionFactory.openSession(false)) {
            int count = sqlSession.insert("insertCar");
            assertEquals(1, count);
            sqlSession.rollback();
        }
    }
}
