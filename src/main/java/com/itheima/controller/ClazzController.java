package com.itheima.controller;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    /**
     * 查询所有班级(给学生模块使用的)
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有班级");
        return Result.success(clazzService.findAll());
    }

    /**
     * 分页查询班级
     */
    @GetMapping
    public Result pageQuery(String name, LocalDate begin, LocalDate end, Integer page, Integer pageSize) {
        log.info("分页查询班级, 参数: {}, {}, {}, {}, {}", name, begin, end, page, pageSize);
        PageBean pageBean = clazzService.page(name, begin, end, page, pageSize);
        return Result.success(pageBean);
    }

    /**
     * 新增班级
     */
    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        log.info("新增班级: {}", clazz);
        clazzService.save(clazz);
        return Result.success();
    }

    /**
     * 根据id查询班级信息
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info(" 根据id查询班级信息 : " + id);
        return Result.success(clazzService.getInfo(id));
    }

    /**
     * 根据id删除班级
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info(" 根据id删除班级 : " + id);
        clazzService.deleteById(id);
        return Result.success();
    }

    /**
     * 更新班级信息
     */
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("更新班级信息: {}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }

}
