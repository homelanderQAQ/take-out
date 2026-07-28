package com.sky.service;

import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;

/**
 * ClassName:UserService
 * Package:com.sky.service
 * Description:
 *
 * @Author Heisenberg
 * @Create 2026/7/27 18:26
 * @Version 1.0
 */
public interface UserService {

    /**
     * 微信登录
     * @param userLoginDTO
     * @return
     */
    User wxLogin(UserLoginDTO userLoginDTO);

}
