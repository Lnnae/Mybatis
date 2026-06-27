package com.atguigu.mybatis.pojo;

import lombok.*;

import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/26
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Dept {
    private Integer deptId;
    private String deptName;
    private List<Emp> emps;
}
