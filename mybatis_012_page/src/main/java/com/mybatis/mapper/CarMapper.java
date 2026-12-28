package com.mybatis.mapper;

import com.mybatis.pojo.Car;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CarMapper {

    /**
     * 通过分页的方式获取Car列表
     *
     * @param startIndex 起始下标（偏移量）
     * @param pageSize   每页显示记录条数
     * @return
     */
    List<Car> selectAllByPage(@Param("startIndex") Integer startIndex, @Param("pageSize") Integer pageSize);

    List<Car> selectAll();
}
