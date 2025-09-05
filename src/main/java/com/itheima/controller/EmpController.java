package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/api/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    /**
     * 员工分页查询
     */
    @GetMapping
    public Result pageQuery(EmpQueryParam query) {
        log.info("员工分页查询, 参数: {}", query);
        PageBean page = empService.page(query);
        return Result.success(page);
    }

    /**
     * 根据id查询员工 http://localhost:8080/api/emps/25
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询员工信息: {}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 新增员工
     */
    @PostMapping
    public Result add(@RequestBody Emp emp) throws Exception {
        log.info("新增员工: {}", emp);
        empService.add(emp);
        return Result.success();
    }

    /**
     * 修改员工
     */
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("根据ID修改员工详细信息, {}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 批量删除员工
     */
    @DeleteMapping
    public Result batchDelete(@RequestParam List<Integer> ids) {
        log.info("批量删除员工, ids: {}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 查询所有员工
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工");
        return Result.success(empService.list());
    }
}

