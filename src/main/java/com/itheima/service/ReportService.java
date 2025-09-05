package com.itheima.service;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    /**
     * 统计职位人数
     */
    JobOption empJobData();

    /**
     * 统计性别人数
     */
    List<Map> empGenderData();

    /**
     * 统计学员的学历信息
     */
    List<Map> getStudentDegreeData();

    /**
     * 班级人数统计
     */
    ClazzCountOption getStudentCountData();
}
