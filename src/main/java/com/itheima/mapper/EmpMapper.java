package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

    /**
     * 员工查询
     */
    List<Emp> list(EmpQueryParam queryParam);

    /**
     * 插入员工数据
     */
    @Options(useGeneratedKeys = true, keyProperty = "id") //需要获取数据库自动增长的主键, 并赋值给emp对象的id属性
    @Insert("insert into t_emp (username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) values " +
            "(#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    /**
     * 根据ID批量删除员工信息
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据ID查询员工详细信息
     */
    Emp getById(Integer id);

    /**
     * 根据ID更新员工信息
     */
    void update(Emp emp);


    /**
     * 查询每个职位对应的人数
     */
    @MapKey("pos")
    List<Map> getJobData();


    @MapKey("name")
        //可以不写
    List<Map> getGenderData();

    /**
     * 根据用户名及密码查询员工
     */
    @Select("select * from t_emp where username = #{username} and password = #{password}")
    Emp getByUsernameAndPassword(Emp emp);
}
