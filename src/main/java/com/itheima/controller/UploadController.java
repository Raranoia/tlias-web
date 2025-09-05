package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.util.AliyunOSSUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

/**
 * 文件上传的Controller
 */
@Slf4j
@RequestMapping("/api")
@RestController
public class UploadController {
    /**
     * 文件上传
     * MultipartFile:框架提供接收文件对象
     */
    @PostMapping("/upload")
    @SneakyThrows
    public Result upload(MultipartFile file) {
        log.info("文件上传开始：{}", file.getOriginalFilename());
        //文件流
        InputStream is = file.getInputStream();
        //文件名称
        String fileName = file.getOriginalFilename(); //xxx.jpg => 时间戳.jpg
        String newFileName = System.currentTimeMillis() + fileName.substring(fileName.lastIndexOf("."));
        //调用工具类上传，得到文件上传之后的访问地址
        String url = AliyunOSSUtils.uploadFile(is, newFileName);
        return Result.success(url);
    }

}
