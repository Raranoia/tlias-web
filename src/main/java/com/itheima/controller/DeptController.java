package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门管理Controller
 */
@Slf4j
@RequestMapping("/api/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    /**
     * 查询所有部门
     */
    @GetMapping
    public Result getAll() throws  Exception {
        log.info(" 查询所有部门");
        List<Dept> list = deptService.list();
        return Result.success(list);
    }

    /**
     * 根据id查询部门信息
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info(" 根据id查询部门信息 : " + id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    /**
     * 根据id删除部门，请求路径：/api/depts?id=1
     */
    @DeleteMapping
    public Result deleteById(Integer id) {
        log.info(" 删除部门 : " + id);
        deptService.delete(id);
        return Result.success();
    }

    /**
     * 新增部门
     */
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info(" 新增部门 : " + dept);
        deptService.add(dept);
        return Result.success();
    }


    /**
     * 修改部门
     */
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info(" 修改部门 : " + dept);
        deptService.update(dept);
        return Result.success();
    }


}
