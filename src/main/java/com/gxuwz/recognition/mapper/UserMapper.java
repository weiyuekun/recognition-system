package com.gxuwz.recognition.mapper;

import com.gxuwz.recognition.entity.User;

/**
 * 用户数据访问接口，SQL 写在 resources/mapper/UserMapper.xml。
 * 单参数方法，MyBatis 3.3.0 下直接按参数名取值即可，不需要 @Param。
 */
public interface UserMapper {

    /** 按登录账号查询用户，联表带出部门名称 */
    User selectByAccount(String account);
}
