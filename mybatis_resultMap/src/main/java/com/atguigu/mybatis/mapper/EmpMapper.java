package com.atguigu.mybatis.mapper;

import com.atguigu.mybatis.pojo.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface EmpMapper {
    Emp getEmpId(@Param("empId") Integer id);

    /**
     * 获取员工以及Dept的id中的信息
     */
    Emp getEmpIdDept(@Param("EmpId") Integer EmpId);

    /**
     * 分布查询
     */
    Emp getEmpIdDeptOneByOne(@Param("EmpId") Integer EmpId);


}
