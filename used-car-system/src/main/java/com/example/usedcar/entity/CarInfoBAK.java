package com.example.usedcar.entity;

import lombok.Data;
import org.apache.ibatis.type.Alias;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 车辆信息实体类
 */
@Data  // Lombok自动生成get/set/toString
@Alias("CarInfoBAK")   // 显式指定别名（MP和原生MyBatis都能识别）
public class CarInfoBAK {
    private Long id;             // 主键ID
    private String carNo;        // 车牌号
    private String carBrand;     // 品牌
    private String carModel;     // 型号
    private Integer carYear;     // 上牌年份
    private BigDecimal mileage;  // 里程（万公里）
    private BigDecimal price;    // 报价（万）
    private Integer status;      // 状态：1-在售 2-已售出 3-下架
    private Date createTime;     // 创建时间
    private Date updateTime;     // 更新时间
}