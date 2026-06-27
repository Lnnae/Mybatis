package com.atguigu.mybatis.mapper;

import com.atguigu.mybatis.pojo.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DynamicSQLMapper {
    List<Emp> getEmpByCondition(Emp emp);
    List<Emp> getEmpListByChoose(Emp emp);

    /*
    * 添加
    * */
    void InsertList(@Param("emp") List<Emp> emp);
    /*
     *删除
     * */
    int  DeleteList(@Param("empDelete") List<Integer> emp);
}
