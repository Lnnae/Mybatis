import com.aliyun.mybatis.UserMapper;
import com.aliyun.mybatis.pojo.user;
import com.aliyun.mybatis.utils.SqlSessiomutils;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/**
 * @author 韩伟庆
 * @data 2026/6/22
 */
public class MybatisTest {

    @Test
    public void Mybatisinsert() throws IOException {
        //1.读取MyBatis的核心配置文件
        InputStream inputStream = Resources.getResourceAsStream("mybatis_config.xml");
        //2.创建SqlSessionFactoryBuilder对象
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
        //3.通过核心配置文件所对应的字节输入流创建工厂类SqlSessionFactory，生产SqlSession对象
        SqlSessionFactory sessionFactory = sqlSessionFactoryBuilder.build(inputStream);
        //4.
        SqlSession sqlSession = sessionFactory.openSession(true);
        //5.获取user的代理实现对象
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        //6.调用mapper的接口方法
        int i = mapper.insertUser();
        //sqlSession.commit();
        System.out.println("i = " + i);
    }

    @Test
    //更新
    public void Mybatisinsert2(){
        SqlSession sqlSeesion = SqlSessiomutils.getSqlSeesion();
        UserMapper mapper = sqlSeesion.getMapper(UserMapper.class);
        mapper.updataUser();
        sqlSeesion.close();
    }
    @Test
    //删除
    public void Mybatisinsert3(){
        SqlSession sqlSeesion = SqlSessiomutils.getSqlSeesion();
        UserMapper mapper = sqlSeesion.getMapper(UserMapper.class);
        mapper.deleteUser();
        sqlSeesion.close();
    }
    @Test
    //查
    public void Mybatisinsert4(){
        SqlSession sqlSeesion = SqlSessiomutils.getSqlSeesion();
        UserMapper mapper = sqlSeesion.getMapper(UserMapper.class);
        user userById = mapper.getUserById();
        System.out.println("userById = " + userById);
        sqlSeesion.close();
    }

    @Test
    //查
    public void Mybatisinsert5(){
        SqlSession sqlSeesion = SqlSessiomutils.getSqlSeesion();
        UserMapper mapper = sqlSeesion.getMapper(UserMapper.class);
        Iterator<user> iterator = mapper.getUserList().iterator();
        while (iterator.hasNext()) {
            user next =  iterator.next();
            System.out.println("next = " + next);
        }
        sqlSeesion.close();
    }

}
