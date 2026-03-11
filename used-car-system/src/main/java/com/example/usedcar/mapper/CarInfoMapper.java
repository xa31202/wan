package com.example.usedcar.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.usedcar.entity.CarInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

// 继承BaseMapper<实体类>，自动获得CRUD方法
// 如果父类的接口与XML里的sql一致，也就会沿用mybatis的功能，优先调用XML里的实现。XML文件本身就是该类的一个实现类
@Mapper
public interface CarInfoMapper extends BaseMapper<CarInfo> {
    // 无需写任何方法！MP自动实现：insert/deleteById/updateById/selectById/selectList...

    // 根据ID查询 与BaseMapper类的接口一致  优先调用本类的方法
//    CarInfo selectById(Long id);

    // 新增：带条件的分页查询
    List<CarInfo> selectByConditionWj(Map<String, Object> params);
}