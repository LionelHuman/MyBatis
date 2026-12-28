package com.mybatis.mapper;

import com.mybatis.pojo.Car;

import java.util.List;

/**
 * Car的sql映射对象
 * @author Lionel Human
 */
public interface CarMapper {

    /**
     * 根据car_type获取Car
     * @param carType
     * @return
     */
    List<Car> selectByCarType(String carType);

    /**
     * 根据表名查询所有的Car
     * @param tableName
     * @return
     */
    List<Car> selectAllByTableName(String tableName);
}
