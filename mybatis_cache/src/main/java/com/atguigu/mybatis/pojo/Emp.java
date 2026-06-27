package com.atguigu.mybatis.pojo;

import lombok.*;

/**
 * @author 韩伟庆
 * @data 2026/6/27
 */
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Emp {
    private Integer empID;
    private String empName;
    private Integer age;
    private String gender;
}
