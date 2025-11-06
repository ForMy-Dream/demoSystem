import request from '@/utils/request'

// 查询学生列表
export function listStudents(query) {
  return request({
    url: '/develop/students/list',
    method: 'get',
    params: query
  })
}

// 查询学生详细
export function getStudents(stuId) {
  return request({
    url: '/develop/students/' + stuId,
    method: 'get'
  })
}

// 新增学生
export function addStudents(data) {
  return request({
    url: '/develop/students/add',
    method: 'post',
    data: data
  })
}

// 修改学生
export function updateStudents(data) {
  return request({
    url: '/develop/students/edit',
    method: 'put',
    data: data
  })
}

// 删除学生
export function delStudents(stuId) {
  return request({
    url: '/develop/students/' + stuId,
    method: 'delete'
  })
}
