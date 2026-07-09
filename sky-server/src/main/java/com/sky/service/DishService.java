package com.sky.service;

import com.sky.dto.DishDTO;
import org.springframework.stereotype.Service;

/**
 * ClassName:DishService
 * Package:com.sky.service
 * Description:
 *
 * @Author Heisenberg
 * @Create 2026/7/9 16:23
 * @Version 1.0
 */

public interface DishService {

    /**
     * 新增菜品和对应的口味数据
     * @param dishDTO
     */
    public void saveWithFlavor(DishDTO dishDTO);

}
