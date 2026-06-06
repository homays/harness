package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 秒杀商品关联表
 */
@Data
@TableName(value = "t_seckill_goods")
public class SeckillGoods {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 活动ID */
    private Long activityId;

    /** 商品ID */
    private Long goodsId;

    /** 秒杀展示名称(简短，用于列表) */
    private String seckillTitle;

    /** 秒杀展示图片(用于列表) */
    private String seckillImg;

    /** 秒杀价 */
    private BigDecimal seckillPrice;

    /** 秒杀库存总量(不变) */
    private Integer seckillTotal;

    /** 秒杀剩余库存(扣减) */
    private Integer seckillStock;

    /** 秒杀限购数量 */
    private Integer seckillLimit;

    /** 展示排序(数字越小越靠前) */
    private Integer sort;

    /** 版本号(乐观锁) */
    @Version
    private Integer version;

    /** 是否删除(0:未删除 1:已删除) */
    @TableLogic
    private Integer isDeleted;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}