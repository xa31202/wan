package com.example.usedcar.mapper;

import com.example.usedcar.entity.CarInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 车辆信息Mapper（XML版）
 */
@Mapper
public interface CarInfoMapperXML {

    // 新增车辆
    int insert(CarInfo carInfo);

    // 根据ID删除
    int deleteById(Long id);

    // 根据ID更新
    int updateById(CarInfo carInfo);

    // 根据ID查询
    CarInfo selectById(Long id);

    // 查询所有车辆
    List<CarInfo> selectAll();

    // 新增：带条件的分页查询
    List<CarInfo> selectByCondition(Map<String, Object> params);
}