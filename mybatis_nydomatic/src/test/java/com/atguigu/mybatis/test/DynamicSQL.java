package com.atguigu.mybatis.test;

import com.atguigu.mybatis.mapper.DynamicSQLMapper;
import com.atguigu.mybatis.pojo.Emp;
import com.atguigu.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/26
 */
public class DynamicSQL {

    @Test
    public void testDynamicSQL(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        DynamicSQLMapper mapper = sqlSession.getMapper(DynamicSQLMapper.class);
        Emp emp = new Emp(null,"Tomes",12,"male");
        List<Emp> empByCondition = mapper.getEmpByCondition(emp);
        empByCondition.forEach(System.out::println);

    }

    @Test
    public void testDynamicSQLByChoose(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        DynamicSQLMapper mapper = sqlSession.getMapper(DynamicSQLMapper.class);
        Emp emp = new Emp(null,"Tomes",12,"male");
        List<Emp> empByCondition = mapper.getEmpListByChoose(emp);
        empByCondition.forEach(System.out::println);

    }


    @Test
    public void testDynamicSQLByForeach(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        DynamicSQLMapper mapper = sqlSession.getMapper(DynamicSQLMapper.class);
        Emp emp = new Emp(null,"Tomes",33,"male");
        Emp emp2 = new Emp(null,"Jake",33,"male");
        Emp emp3 = new Emp(null,"Mana",33,"female");
        List<Emp> emps = Arrays.asList(emp, emp2, emp3);
        mapper.InsertList(emps);
        //删除数据
//        List<Integer> integers = Arrays.asList(12,33);
//        mapper.DeleteList(integers);
    }
}
