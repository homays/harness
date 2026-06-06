package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 秒杀订单表
 */
@Data
@TableName(value = "t_seckill_order")
public class SeckillOrder {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 活动ID */
    private Long activityId;

    /** 商品ID */
    private Long goodsId;

    /** 订单号 */
    private String orderNo;

    /** 秒杀价格(冗余字段) */
    private BigDecimal seckillPrice;

    /** 商品名称(冗余字段) */
    private String goodsName;

    /** 商品图片(冗余字段) */
    private String goodsImg;

    /** 订单状态(0:待支付 1:待发货 2:已发货 3:已收货 4:已退款 5:已取消 6:已关闭) */
    private Integer status;

    /** 订单过期时间 */
    private LocalDateTime expireTime;

    /** 是否删除(0:未删除 1:已删除) */
    @TableLogic
    private Integer isDeleted;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}