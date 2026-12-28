package com.mybatis;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mybatis.mapper.CarMapper;
import com.mybatis.pojo.Car;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PageTest {

    private static SqlSessionFactory buildFactory() throws Exception {
        return new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("mybatis-config.xml"));
    }

    @Test
    public void testPage() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);

            // 页码
            int pageNum = 2;
            // 每页显示记录条数
            int pageSize = 3;
            // 起始下标
            int startIndex = (pageNum - 1) * pageSize;

            List<Car> cars = mapper.selectAllByPage(startIndex, pageSize);
            cars.forEach(System.out::println);

            assertFalse("应能查到数据", cars.isEmpty());
            assertTrue(cars.size() <= pageSize);
        }
    }

    @Test
    public void testPageHelper() throws Exception {
        SqlSessionFactory sqlSessionFactory = buildFactory();
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            CarMapper mapper = sqlSession.getMapper(CarMapper.class);

            // 开启分页
            // 第一个参数：pageNo
            // 第二个参数：pageSize
            PageHelper.startPage(2, 2);

            // 执行查询语句
            List<Car> cars = mapper.selectAll();

            // 获取分页信息对象
            PageInfo<Car> pageInfo = new PageInfo<>(cars, 5);
            System.out.println(pageInfo);

            assertEquals(2, pageInfo.getPageNum());
            assertFalse("应能查到数据", pageInfo.getList().isEmpty());
            assertTrue(pageInfo.getList().size() <= 2);
        }
    }
}
