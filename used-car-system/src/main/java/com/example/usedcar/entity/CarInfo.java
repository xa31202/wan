package com.example.usedcar.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Date;

// 对应数据库表名（如果类名和表名一致，可省略）
@TableName("car_info")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarInfo {
    // 主键自增
    @TableId(type = IdType.AUTO)
    private Long id;

    // 字段映射（如果驼峰匹配，可省略）
    @TableField("car_no")
    private String carNo;

    @TableField("car_brand")
    private String carBrand;

    @TableField("car_model")
    private String carModel;

    @TableField("car_year")
    private Integer carYear;

    private BigDecimal mileage;
    private BigDecimal price;
    private Integer status;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;
}