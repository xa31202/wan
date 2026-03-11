package com.example.usedcar.mapper;

import com.example.usedcar.entity.CarInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 车辆信息Mapper
 */
@Mapper  // 标记为MyBatis映射接口
public interface CarInfoMapperBak {

    // 新增车辆
    @Insert("INSERT INTO car_info (car_no, car_brand, car_model, car_year, mileage, price, status) " +
            "VALUES (#{carNo}, #{carBrand}, #{carModel}, #{carYear}, #{mileage}, #{price}, #{status})")
    int insert(CarInfo carInfo);

    // 根据ID删除
    @Delete("DELETE FROM car_info WHERE id = #{id}")
    int deleteById(Long id);

    // 根据ID更新
    @Update("UPDATE car_info SET car_no = #{carNo}, car_brand = #{carBrand}, car_model = #{carModel}, " +
            "car_year = #{carYear}, mileage = #{mileage}, price = #{price}, status = #{status} WHERE id = #{id}")
    int updateById(CarInfo carInfo);

    // 根据ID查询
    @Select("SELECT * FROM car_info WHERE id = #{id}")
    CarInfo selectById(Long id);

    // 查询所有车辆
    @Select("SELECT * FROM car_info")
    List<CarInfo> selectAll();
}