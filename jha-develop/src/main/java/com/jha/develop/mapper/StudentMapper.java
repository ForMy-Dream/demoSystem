package com.jha.develop.mapper;

import java.util.List;
import com.jha.develop.domain.Student;
import com.jha.develop.domain.Course;

/**
 * 学生Mapper接口
 * 
 * @author JHA
 * @date 2025-11-05
 */
public interface StudentMapper 
{
    /**
     * 查询学生
     * 
     * @param stuId 学生主键
     * @return 学生
     */
    public Student selectStudentByStuId(Long stuId);

    /**
     * 查询学生列表
     * 
     * @param student 学生
     * @return 学生集合
     */
    public List<Student> selectStudentList(Student student);

    /**
     * 新增学生
     * 
     * @param student 学生
     * @return 结果
     */
    public int insertStudent(Student student);

    /**
     * 修改学生
     * 
     * @param student 学生
     * @return 结果
     */
    public int updateStudent(Student student);

    /**
     * 删除学生
     * 
     * @param stuId 学生主键
     * @return 结果
     */
    public int deleteStudentByStuId(Long stuId);

    /**
     * 批量删除学生
     * 
     * @param stuIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStudentByStuIds(Long[] stuIds);

    /**
     * 批量删除课程信息
     * 
     * @param stuIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCourseByStuIds(Long[] stuIds);
    
    /**
     * 批量新增课程信息
     * 
     * @param courseList 课程信息列表
     * @return 结果
     */
    public int batchCourse(List<Course> courseList);
    

    /**
     * 通过学生主键删除课程信息信息
     * 
     * @param stuId 学生ID
     * @return 结果
     */
    public int deleteCourseByStuId(Long stuId);
}
