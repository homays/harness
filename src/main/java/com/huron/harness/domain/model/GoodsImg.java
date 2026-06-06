package com.huron.harness.domain.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 商品图片表
 */
@Data
@TableName(value = "t_goods_img")
public class GoodsImg {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 商品ID */
    private Long goodsId;

    /** 图片URL */
    private String imgUrl;

    /** 排序(数字越小越靠前) */
    private Integer sort;

    private LocalDateTime createTime;
}