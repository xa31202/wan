package com.example.usedcar.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.usedcar.common.Result;
import com.example.usedcar.entity.CarInfo;
import com.example.usedcar.service.CarInfoService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;

/**
 * 车辆信息接口
 */
@RestController
@RequestMapping("/car")  // 接口前缀
public class CarInfoController {

    @Resource
    private CarInfoService carInfoService;

    // 新增车辆 POST请求
    @PostMapping("/add")
    public Result<?> addCar(@RequestBody CarInfo carInfo) {
        int count = carInfoService.addCar(carInfo);
        return count > 0 ? Result.success() : Result.error("新增失败");
    }

    // 删除车辆 GET请求
    @GetMapping("/delete/{id}")
    public Result<?> deleteCar(@PathVariable Long id) {
        int count = carInfoService.deleteCar(id);
        return count > 0 ? Result.success() : Result.error("删除失败");
    }

    // 更新车辆 POST请求
    @PostMapping("/update")
    public Result<?> updateCar(@RequestBody CarInfo carInfo) {
        int count = carInfoService.updateCar(carInfo);
        return count > 0 ? Result.success() : Result.error("更新失败");
    }

    // 根据ID查询 GET请求
    @GetMapping("/get/{id}")
    public Result<CarInfo> getCarById(@PathVariable Long id) {
        CarInfo carInfo = carInfoService.getCarById(id);
        return Result.success(carInfo);
    }

    // 查询所有 GET请求
    @GetMapping("/list")
    public Result<List<CarInfo>> getAllCars() {
        List<CarInfo> list = carInfoService.getAllCars();
        return Result.success(list);
    }

    // 查询 GET请求
    @GetMapping("/selectByConditionWj") //通过XML文件的SQL语句执行
    public Result<List<CarInfo>> selectByConditionWj(@RequestParam HashMap map) {
        List<CarInfo> list = carInfoService.selectByConditionWj(map);
        return Result.success(list);
    }

    // 分页接口修改
    @GetMapping("/page/mp")
    public Result<Page<CarInfo>> pageCarMP(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String carBrand,
            @RequestParam(required = false) Integer carYear
    ) {
        Page<CarInfo> page = carInfoService.pageCar(pageNum, pageSize, carBrand, carYear);
        return Result.success(page);
    }
}