import com.atguigu.mybatis.mapper.DeptMapper;
import com.atguigu.mybatis.mapper.EmpMapper;
import com.atguigu.mybatis.pojo.Dept;
import com.atguigu.mybatis.pojo.Emp;
import com.atguigu.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.Test;

/**
 * @author 韩伟庆
 * @data 2026/6/26
 */
public class ResultMap {

    @Test
    public void ResultMap(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
        Emp empId = mapper.getEmpId(1);
        System.out.println("empId = " + empId);
    }

    @Test
    public void ResultDeptMap(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
        Emp empId = mapper.getEmpIdDept(1);
        System.out.println("empId = " + empId);
    }

    @Test
    public void ResultDeptMapOneByOne(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
        Emp empId = mapper.getEmpIdDeptOneByOne(1);
        System.out.println("empId = " + empId.getEmpID());
    }

    @Test
    public void ResultDeptMapByDeptId(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
        Dept empId = mapper.getDeptAndDeptId(1);
        System.out.println("empId = " + empId );
    }

    @Test
    public void ResultDeptMapStep(){
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        DeptMapper mapper = sqlSession.getMapper(DeptMapper.class);
        Dept empId = mapper.getDeptAndByStep(1);
        System.out.println("empId = " + empId );
    }
}
