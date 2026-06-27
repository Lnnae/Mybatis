package com.atguigu.mybatis.pojo;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class Emp {
    private Integer empID;
    private String empName;
    private Integer age;
    private String gender;
    private Dept dept;


}
