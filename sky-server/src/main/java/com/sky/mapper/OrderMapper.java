package com.sky.mapper;

import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

/**
 * ClassName:OrderMapper
 * Package:com.sky.mapper
 * Description:
 *
 * @Author Heisenberg
 * @Create 2026/7/29 15:27
 * @Version 1.0
 */
@Mapper
public interface OrderMapper {

    /**
     * 插入订单数据
     * @param orders
     */
    void insert(Orders orders);
}
