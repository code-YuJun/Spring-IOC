package com.study.java.dao;

import com.study.java.pojo.Student;

import java.util.List;

public interface StudentDao {
    /**
     * 查询全部学生数据
     * @return
     */
    List<Student> queryAll();
}
