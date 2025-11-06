package com.jha.develop.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.jha.common.annotation.Excel;
import com.jha.common.core.domain.BaseEntity;

/**
 * 菜品口味对象 tb_dish_flavor
 *
 * @author JHA
 * @date 2025-11-05
 */
public class TbDishFlavor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 菜品id */
    @Excel(name = "菜品id")
    private String dishId;

    /** 口味名称 */
    @Excel(name = "口味名称")
    private String name;

    /** 口味数据 */
    @Excel(name = "口味数据")
    private String value;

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
    public void setDishId(String dishId)
    {
        this.dishId = dishId;
    }

    public String getDishId()
    {
        return dishId;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setValue(String value)
    {
        this.value = value;
    }

    public String getValue()
    {
        return value;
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
                .append("name", getName())
                .append("value", getValue())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
