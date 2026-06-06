package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品表
 */
@Data
@TableName(value = "t_goods")
public class Goods {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 商品名称(完整，含规格) */
    private String goodsName;

    /** 商品主图(冗余字段，用于列表展示) */
    private String goodsImg;

    /** 商品原价 */
    private BigDecimal goodsPrice;

    /** 商品状态(0:下架 1:上架) */
    private Integer status;

    /** 是否删除(0:未删除 1:已删除) */
    @TableLogic
    private Integer isDeleted;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}