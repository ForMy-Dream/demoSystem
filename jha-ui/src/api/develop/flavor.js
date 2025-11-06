import request from '@/utils/request'

// 查询菜品口味列表
export function listFlavor(query) {
  return request({
    url: '/develop/flavor/list',
    method: 'get',
    params: query
  })
}

// 查询菜品口味详细
export function getFlavor(id) {
  return request({
    url: '/develop/flavor/' + id,
    method: 'get'
  })
}

// 新增菜品口味
export function addFlavor(data) {
  return request({
    url: '/develop/flavor/add',
    method: 'post',
    data: data
  })
}

// 修改菜品口味
export function updateFlavor(data) {
  return request({
    url: '/develop/flavor/edit',
    method: 'put',
    data: data
  })
}

// 删除菜品口味
export function delFlavor(id) {
  return request({
    url: '/develop/flavor/' + id,
    method: 'delete'
  })
}
