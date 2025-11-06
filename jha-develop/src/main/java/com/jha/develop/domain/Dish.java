package com.jha.develop.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.jha.common.annotation.Excel;
import com.jha.common.core.domain.BaseEntity;

/**
 * 菜品信息对象 dish
 * 
 * @author JHA
 * @date 2025-11-05
 */
@Data
public class Dish extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 菜品ID */
    private Long id;

    /** 菜品名称 */
    @Excel(name = "菜品名称")
    private String name;

    /** 菜品价格 */
    @Excel(name = "菜品价格")
    private BigDecimal price;

    /** 菜品图片URL */
    @Excel(name = "菜品图片URL")
    private String image;

    /** 菜品描述 */
    @Excel(name = "菜品描述")
    private String description;

    /** 分类ID */
    private Long categoryId;

    /** 烹饪时间(分钟) */
    private Long cookingTime;

    /** 辣度等级(0不辣 1微辣 2中辣 3重辣) */
    private Integer spicyLevel;

    /** 是否推荐(0否 1是) */
    private String isRecommend;

    /** 是否热销(0否 1是) */
    private String isHot;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private Long stockQuantity;

    /** 销量 */
    @Excel(name = "销量")
    private Long salesVolume;

    /** 状态(0正常 1停用) */
    @Excel(name = "状态(0正常 1停用)")
    private String status;

    /** 删除标志(0存在 2删除) */
    private String delFlag;

    /** 菜品口味信息 */
    private List<DishFlavor> dishFlavorList;
    private Date createTime;
    private Date updateTime;
    private String createBy;
    private String updateBy;
}
