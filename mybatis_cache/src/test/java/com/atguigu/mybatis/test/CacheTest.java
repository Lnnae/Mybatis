package com.atguigu.mybatis.test;

import com.atguigu.mybatis.mapper.CacheMapper;
import com.atguigu.mybatis.pojo.Emp;
import com.atguigu.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;

/**
 * @author 韩伟庆
 * @data 2026/6/27
 */
public class CacheTest {

    /*
     *   第一次查询：
            用户 → Mapper → SqlSession → 数据库 → 结果存入缓存 → 返回
        第二次查询（相同条件）：
        用户 → Mapper → SqlSession → 从缓存取 → 直接返回（不走数据库）
    * */
    @Test
    public void CacheTest(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        CacheMapper mapper = sqlSession.getMapper(CacheMapper.class);
        Emp emp1 = mapper.GetEmpId(1);
        System.out.println("emp1 = " + emp1);
        //手动清空后不会触发一级缓存
        sqlSession.clearCache();
        Emp emp2 = mapper.GetEmpId(1);
        System.out.println("emp2 = " + emp2);
        System.out.println(emp1 == emp2); // true
    }

    @Test
    public void CacheTest2() throws IOException {
        InputStream resourceAsStream = Resources.getResourceAsStream("mybatis-config.xml");
        SqlSessionFactory build = new SqlSessionFactoryBuilder().build(resourceAsStream);

        SqlSession sqlSession1 = build.openSession(true);
        CacheMapper mapper = sqlSession1.getMapper(CacheMapper.class);
        Emp emp = mapper.GetEmpId(1);
        System.out.println("emp = " + emp);
        sqlSession1.close();

        SqlSession sqlSession2 = build.openSession(true);
        CacheMapper mapper2 = sqlSession2.getMapper(CacheMapper.class);
        Emp emp2 = mapper2.GetEmpId(1);
        System.out.println("emp2 = " + emp2);
        System.out.println(emp==emp2);
        sqlSession2.close();
    }
}
