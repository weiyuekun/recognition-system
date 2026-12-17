package com.gxuwz.recognition.service.impl;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gxuwz.recognition.entity.User;
import com.gxuwz.recognition.mapper.UserMapper;
import com.gxuwz.recognition.service.UserService;
import com.gxuwz.recognition.util.PasswordUtil;

/**
 * 登录业务实现。
 * 项目没有引入 MyBatis-Spring（它要求 MyBatis 3.5.6+，与课程指定的 3.3.0 冲突），
 * 所以这里直接用 SqlSessionFactory 打开会话、获取 Mapper、用完关闭。
 */
@Service
public class UserServiceImpl implements UserService {

    private final SqlSessionFactory sqlSessionFactory;

    @Autowired
    public UserServiceImpl(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    @Override
    public User login(String account, String rawPassword) {
        if (account == null || account.trim().isEmpty()
                || rawPassword == null || rawPassword.isEmpty()) {
            return null;
        }
        try (SqlSession session = sqlSessionFactory.openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.selectByAccount(account.trim());
            if (user == null) {
                return null;
            }
            if (user.getStatus() == null || user.getStatus() != 1) {
                return null;
            }
            if (!PasswordUtil.matches(user.getPassword(), rawPassword)) {
                return null;
            }
            // 散列值不带到页面和会话里
            user.setPassword(null);
            return user;
        }
    }
}
