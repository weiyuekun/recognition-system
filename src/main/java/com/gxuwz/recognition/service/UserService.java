package com.gxuwz.recognition.service;

import com.gxuwz.recognition.entity.User;

/**
 * 用户业务接口。
 */
public interface UserService {

    /**
     * 登录校验。
     *
     * @param account     登录账号
     * @param rawPassword 明文密码
     * @return 校验通过返回用户对象（已清空密码散列），否则返回 null
     */
    User login(String account, String rawPassword);
}
