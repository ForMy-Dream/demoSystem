package com.jha.develop.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.jha.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.jha.develop.domain.Course;
import com.jha.develop.mapper.StudentMapper;
import com.jha.develop.domain.Student;
import com.jha.develop.service.IStudentService;

/**
 * 学生Service业务层处理
 * 
 * @author JHA
 * @date 2025-11-05
 */
@Service
public class StudentServiceImpl implements IStudentService 
{
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 查询学生
     * 
     * @param stuId 学生主键
     * @return 学生
     */
    @Override
    public Student selectStudentByStuId(Long stuId)
    {
        return studentMapper.selectStudentByStuId(stuId);
    }

    /**
     * 查询学生列表
     * 
     * @param student 学生
     * @return 学生
     */
    @Override
    public List<Student> selectStudentList(Student student)
    {
        return studentMapper.selectStudentList(student);
    }

    /**
     * 新增学生
     * 
     * @param student 学生
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStudent(Student student)
    {
        int rows = studentMapper.insertStudent(student);
        insertCourse(student);
        return rows;
    }

    /**
     * 修改学生
     * 
     * @param student 学生
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStudent(Student student)
    {
        studentMapper.deleteCourseByStuId(student.getStuId());
        insertCourse(student);
        return studentMapper.updateStudent(student);
    }

    /**
     * 批量删除学生
     * 
     * @param stuIds 需要删除的学生主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStudentByStuIds(Long[] stuIds)
    {
        studentMapper.deleteCourseByStuIds(stuIds);
        return studentMapper.deleteStudentByStuIds(stuIds);
    }

    /**
     * 删除学生信息
     * 
     * @param stuId 学生主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStudentByStuId(Long stuId)
    {
        studentMapper.deleteCourseByStuId(stuId);
        return studentMapper.deleteStudentByStuId(stuId);
    }

    /**
     * 新增课程信息信息
     * 
     * @param student 学生对象
     */
    public void insertCourse(Student student)
    {
        List<Course> courseList = student.getCourseList();
        Long stuId = student.getStuId();
        if (StringUtils.isNotNull(courseList))
        {
            List<Course> list = new ArrayList<Course>();
            for (Course course : courseList)
            {
                course.setStuId(stuId);
                list.add(course);
            }
            if (list.size() > 0)
            {
                studentMapper.batchCourse(list);
            }
        }
    }
}
