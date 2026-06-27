package com.atguigu.mybatis.mapper;

import com.atguigu.mybatis.pojo.Dept;
import com.atguigu.mybatis.pojo.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DeptMapper {

    Dept getEmpAndDeptStep(@Param("deptId") Integer deptId);

    /**
     * 一对多关系
     */
    Dept getDeptAndDeptId(@Param("deptId") Integer deptId);

    /**
     * 第一步
     * 分布查询
     * 一对多关系
     */
    Dept getDeptAndByStep(@Param("deptId") Integer deptId);
    /**
     * 第二步
     * 分布查询
     * 一对多关系
     */
    List<Emp> getDeptAndByStep2(@Param("deptId") Integer deptId);

}
