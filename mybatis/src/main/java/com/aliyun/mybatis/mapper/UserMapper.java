package com.aliyun.mybatis;

import com.aliyun.mybatis.pojo.user;

import java.util.List;

public interface UserMapper {
    int insertUser();

    void updataUser();
    void deleteUser();
    user getUserById();
    List<user>getUserList();
    user getUser(String name);
}
