package com.nuanyu.service;

import com.nuanyu.dto.LoginDTO;
import com.nuanyu.dto.RegisterDTO;
import com.nuanyu.dto.UserInfoDTO;

public interface UserService {
    
    /**
     * 用户注册
     */
    void register(RegisterDTO registerDTO);
    
    /**
     * 用户登录
     */
    String login(LoginDTO loginDTO);
    
    /**
     * 获取当前登录用户信息
     */
    UserInfoDTO getCurrentUserInfo();
    
    /**
     * 退出登录
     */
    void logout();
}
