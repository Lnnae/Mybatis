package com.aliyun.mybatis.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 韩伟庆
 * @data 2026/6/19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class user {
    private int id;
    private String username;
    private String passward;
    private int age;
    private String gender;
    private String email;

}
