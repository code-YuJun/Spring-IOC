package com.study.java.test;

import com.study.java.config.JavaConfig;
import com.study.java.controller.StudentController;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// 测试类
public class SpringIocTest {
    @Test
    public void test () {
        // 创建 IOC 容器，需要传进去一个 Class 对象，而不是 类型
        AnnotationConfigApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(JavaConfig.class);
        StudentController studentController = applicationContext.getBean(StudentController.class);
        // 调用 Controller 的方法，模拟调用接口
        studentController.findAll();
    }
}
