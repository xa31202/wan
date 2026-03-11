package com.example.usedcar.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.usedcar.entity.CarInfo;
import com.example.usedcar.mapper.CarInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class CarInfoService {

    @Autowired
    private CarInfoMapper carInfoMapper;

    // ========== MP自动实现的CRUD ==========
    public int addCar(CarInfo carInfo) {
        return carInfoMapper.insert(carInfo); // MP自动实现
    }

    public int deleteCar(Long id) {
        return carInfoMapper.deleteById(id); // MP自动实现
    }

    public int updateCar(CarInfo carInfo) {
        return carInfoMapper.updateById(carInfo); // MP自动实现
    }

    public CarInfo getCarById(Long id) {
        return carInfoMapper.selectById(id); // MP自动实现
    }

    public List<CarInfo> getAllCars() {
        return carInfoMapper.selectList(null); // MP自动实现（null表示无条件）
    }

    public List<CarInfo> selectByConditionWj(HashMap map){
        return carInfoMapper.selectByConditionWj(map);
    }

    // ========== MP实现分页+条件查询 ==========
    public Page<CarInfo> pageCar(Integer pageNum, Integer pageSize, String carBrand, Integer carYear) {
        // 1. 构建分页对象
        Page<CarInfo> page = new Page<>(pageNum, pageSize);

        // 2. 构建条件查询器（LambdaQueryWrapper：避免硬编码字段名）
        LambdaQueryWrapper<CarInfo> wrapper = new LambdaQueryWrapper<>();
        if (carBrand != null && !carBrand.isEmpty()) {
            wrapper.eq(CarInfo::getCarBrand, carBrand); // 等于：car_brand = ?
        }
        if (carYear != null) {
            wrapper.ge(CarInfo::getCarYear, carYear); // 大于等于：car_year >= ?
        }
        wrapper.orderByDesc(CarInfo::getCreateTime); // 按创建时间倒序

        // 3. 执行分页查询（MP自动分页）
        return carInfoMapper.selectPage(page, wrapper);
    }
}