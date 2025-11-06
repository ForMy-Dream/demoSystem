package com.jha.develop.mapper;

import java.util.List;
import com.jha.develop.domain.Dish;
import com.jha.develop.domain.DishFlavor;

/**
 * 菜品信息Mapper接口
 * 
 * @author JHA
 * @date 2025-11-05
 */
public interface DishMapper 
{
    /**
     * 查询菜品信息
     * 
     * @param id 菜品信息主键
     * @return 菜品信息
     */
    public Dish selectDishById(Long id);

    /**
     * 查询菜品信息列表
     * 
     * @param dish 菜品信息
     * @return 菜品信息集合
     */
    public List<Dish> selectDishList(Dish dish);

    /**
     * 新增菜品信息
     * 
     * @param dish 菜品信息
     * @return 结果
     */
    public int insertDish(Dish dish);

    /**
     * 修改菜品信息
     * 
     * @param dish 菜品信息
     * @return 结果
     */
    public int updateDish(Dish dish);

    /**
     * 删除菜品信息
     * 
     * @param id 菜品信息主键
     * @return 结果
     */
    public int deleteDishById(Long id);

    /**
     * 批量删除菜品信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDishByIds(Long[] ids);

    /**
     * 批量删除菜品口味
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDishFlavorByDishIds(Long[] ids);
    
    /**
     * 批量新增菜品口味
     * 
     * @param dishFlavorList 菜品口味列表
     * @return 结果
     */
    public int batchDishFlavor(List<DishFlavor> dishFlavorList);
    

    /**
     * 通过菜品信息主键删除菜品口味信息
     * 
     * @param id 菜品信息ID
     * @return 结果
     */
    public int deleteDishFlavorByDishId(Long id);
}
