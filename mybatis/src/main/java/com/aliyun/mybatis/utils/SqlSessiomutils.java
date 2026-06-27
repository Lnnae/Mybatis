package com.aliyun.mybatis.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.log4j.lf5.util.Resource;

import java.io.IOException;
import java.io.InputStream;

/**
 * @author 韩伟庆
 * @data 2026/6/22
 */
public class SqlSessiomutils {
    public static SqlSession getSqlSeesion(){
        SqlSession sqlSession =null;
        try {
            InputStream inputStream = Resources.getResourceAsStream("mybatis_config.xml");
            SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
            SqlSessionFactory build = sqlSessionFactoryBuilder.build(inputStream);


            sqlSession = build.openSession(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sqlSession;
    }
}
