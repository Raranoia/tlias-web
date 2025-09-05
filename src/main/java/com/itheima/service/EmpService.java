package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageBean;

import java.util.List;

public interface EmpService {
    /**
     * 分页条件查询
     */
    PageBean page(EmpQueryParam queryParam);

    /**
     * 新增员工
     * @param emp
     */
    void add(Emp emp) throws Exception;

    /**
     * 批量删除
     */
    void delete(List<Integer> ids);

    /**
     * 根据ID查询员工详细信息
     */
    Emp getInfo(Integer id);

    /**
     * 根据ID修改员工
     */
    void update(Emp emp);

    /**
     * 查询所有的员工数据
     */
    List<Emp> list();

    /**
     * 登录
     */
    LoginInfo login(Emp emp);
}
