package com.jha.develop.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.jha.common.annotation.Excel;
import com.jha.common.core.domain.BaseEntity;

/**
 * 课程信息对象 course
 * 
 * @author JHA
 * @date 2025-11-05
 */
public class Course extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 课程编号 */
    private Long couId;

    /** 课程名称 */
    @Excel(name = "课程名称")
    private String couName;

    /** 学生编号 */
    @Excel(name = "学生编号")
    private Long stuId;

    public void setCouId(Long couId) 
    {
        this.couId = couId;
    }

    public Long getCouId() 
    {
        return couId;
    }
    public void setCouName(String couName) 
    {
        this.couName = couName;
    }

    public String getCouName() 
    {
        return couName;
    }
    public void setStuId(Long stuId) 
    {
        this.stuId = stuId;
    }

    public Long getStuId() 
    {
        return stuId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("couId", getCouId())
            .append("couName", getCouName())
            .append("stuId", getStuId())
            .toString();
    }
}
