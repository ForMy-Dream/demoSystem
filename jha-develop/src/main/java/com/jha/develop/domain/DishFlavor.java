package com.jha.develop.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.jha.common.annotation.Excel;
import com.jha.common.core.domain.BaseEntity;

/**
 * 菜品口味对象 dish_flavor
 * 
 * @author JHA
 * @date 2025-11-05
 */
public class DishFlavor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 口味ID */
    private Long id;

    /** 菜品ID */
    @Excel(name = "菜品ID")
    private Long dishId;

    /** 口味名称 */
    @Excel(name = "口味名称")
    private String flavorName;

    /** 口味值 */
    @Excel(name = "口味值")
    private String flavorValue;

    /** 口味类型 */
    @Excel(name = "口味类型")
    private String flavorType;

    /** 附加价格 */
    @Excel(name = "附加价格")
    private BigDecimal additionalPrice;

    /** 是否默认口味(0否 1是) */
    @Excel(name = "是否默认口味(0否 1是)")
    private String isDefault;

    /** 排序 */
    @Excel(name = "排序")
    private Long sortOrder;

    /** 状态(0正常 1停用) */
    @Excel(name = "状态(0正常 1停用)")
    private String status;

    /** 删除标志(0存在 2删除) */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setDishId(Long dishId) 
    {
        this.dishId = dishId;
    }

    public Long getDishId() 
    {
        return dishId;
    }
    public void setFlavorName(String flavorName) 
    {
        this.flavorName = flavorName;
    }

    public String getFlavorName() 
    {
        return flavorName;
    }
    public void setFlavorValue(String flavorValue) 
    {
        this.flavorValue = flavorValue;
    }

    public String getFlavorValue() 
    {
        return flavorValue;
    }
    public void setFlavorType(String flavorType) 
    {
        this.flavorType = flavorType;
    }

    public String getFlavorType() 
    {
        return flavorType;
    }
    public void setAdditionalPrice(BigDecimal additionalPrice) 
    {
        this.additionalPrice = additionalPrice;
    }

    public BigDecimal getAdditionalPrice() 
    {
        return additionalPrice;
    }
    public void setIsDefault(String isDefault) 
    {
        this.isDefault = isDefault;
    }

    public String getIsDefault() 
    {
        return isDefault;
    }
    public void setSortOrder(Long sortOrder) 
    {
        this.sortOrder = sortOrder;
    }

    public Long getSortOrder() 
    {
        return sortOrder;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("dishId", getDishId())
            .append("flavorName", getFlavorName())
            .append("flavorValue", getFlavorValue())
            .append("flavorType", getFlavorType())
            .append("additionalPrice", getAdditionalPrice())
            .append("isDefault", getIsDefault())
            .append("sortOrder", getSortOrder())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
