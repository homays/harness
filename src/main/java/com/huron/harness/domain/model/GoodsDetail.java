package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 商品详情表
 */
@Data
@TableName(value = "t_goods_detail")
public class GoodsDetail {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 商品ID */
    private Long goodsId;

    /** 商品详情(HTML/富文本) */
    private String detailContent;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}