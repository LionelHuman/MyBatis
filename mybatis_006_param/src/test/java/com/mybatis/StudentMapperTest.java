package com.mybatis;

import com.mybatis.mapper.StudentMapper;
import com.mybatis.pojo.Student;
import com.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StudentMapperTest {

    @Test
    public void testSelectByBirth() throws Exception {
        // t_student 现有数据的 birth 都是 1980-10-12
        Date birth = new SimpleDateFormat("yyyy-MM-dd").parse("1980-10-12");

        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByBirth(birth);

            students.forEach(System.out::println);
            assertFalse("没有查到任何学生", students.isEmpty());
            assertEquals(2, students.size());

            List<String> names = students.stream().map(Student::getName).toList();
            assertTrue(names.contains("张三"));
            assertTrue(names.contains("李四"));
        }
    }

    @Test
    public void testSelectByBirthLocalDate() {
        LocalDate birth = LocalDate.of(1980, 10, 12);

        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByBirthLocalDate(birth);

            assertEquals(2, students.size());
            List<String> names = students.stream().map(Student::getName).toList();
            assertTrue(names.contains("张三"));
            assertTrue(names.contains("李四"));
        }
    }

    @Test
    public void testSelectByParamMap() {
        // 8.2 Map参数：key 必须和 XML 里 #{...} 的名字一致
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("name", "张三");
        paramMap.put("age", 45);

        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByParamMap(paramMap);

            assertEquals(1, students.size());
            assertEquals("张三", students.get(0).getName());
        }
    }

    @Test
    public void testInsert() throws Exception {
        // 8.3 实体类参数
        Student student = new Student();
        student.setName("王五");
        student.setAge(20);
        student.setHeight(1.75);
        student.setSex('男');
        student.setBirth(new SimpleDateFormat("yyyy-MM-dd").parse("2022-08-16"));

        // 手动提交模式：测试结束回滚，避免往数据库留脏数据
        try (SqlSession session = SqlSessionUtil.openSession(false)) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);

            assertEquals(1, mapper.insert(student));
            // 同一个事务内能查到刚插入的数据
            assertEquals(1, mapper.selectByNameAndAge("王五", 20).size());

            session.rollback();
        }
    }

    @Test
    public void testSelectByStudent() {
        // 8.3 实体类参数作为查询条件
        Student condition = new Student();
        condition.setName("张三");
        condition.setAge(45);

        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByStudent(condition);

            assertEquals(1, students.size());
            assertEquals("张三", students.get(0).getName());
        }
    }

    @Test
    public void testSelectByNameAndSex() {
        // 8.4 多参数（无 @Param）：XML 中用 param1、param2
        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByNameAndSex("张三", '男');

            assertEquals(1, students.size());
            assertEquals("张三", students.get(0).getName());
        }
    }

    @Test
    public void testSelectByNameAndAge() {
        // 8.5 @Param 命名参数
        try (SqlSession session = SqlSessionUtil.openSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            List<Student> students = mapper.selectByNameAndAge("张三", 45);

            assertEquals(1, students.size());
            assertEquals("张三", students.get(0).getName());
        }
    }
}
