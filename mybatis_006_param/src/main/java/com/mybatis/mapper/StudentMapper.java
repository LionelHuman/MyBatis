package com.mybatis.mapper;

import com.mybatis.pojo.Student;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 学生数据Sql映射器
 *
 * @author Lionel Human
 */
public interface StudentMapper {

    /**
     * 8.1 单个简单类型参数：根据 birth 查询。
     * 只有一个简单类型参数时，#{} 中写什么名字都能取到这个参数，推荐写见名知意的。
     */
    List<Student> selectByBirth(Date birth);

    /**
     * 8.1.2 单个简单类型参数小细节：参数类型是 LocalDate，MyBatis 有内置的 TypeHandler。
     */
    List<Student> selectByBirthLocalDate(LocalDate birth);

    /**
     * 8.2 Map参数：SQL 中直接使用 Map 的 key。
     */
    List<Student> selectByParamMap(Map<String, Object> paramMap);

    /**
     * 8.3 实体类参数：SQL 中直接使用实体类的属性名。
     */
    int insert(Student student);

    /**
     * 8.3 实体类参数：把查询条件封装到 Student 对象里。
     */
    List<Student> selectByStudent(Student student);

    /**
     * 8.4 多参数（不使用 @Param）：
     * 可用名称为 param1、param2（始终可用）；
     * 编译时加了 -parameters 的话，也可以用实际参数名 name、sex。
     */
    List<Student> selectByNameAndSex(String name, Character sex);

    /**
     * 8.5 @Param注解（命名参数）。
     */
    List<Student> selectByNameAndAge(@Param("name") String name, @Param("age") int age);
}
