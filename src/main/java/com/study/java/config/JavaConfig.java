package com.study.java.config;

import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

// 标识这是一个 Spring 配置类，Spring 在启动时会解析这个类
@Configuration
// 让 Spring 扫描指定包下的组件，并自动注册 Bean。@Component、@Service、@Controller、@Repository 等注解的类，
@ComponentScan(basePackages = "com.study.java")
/* 引入外部的属性配置文件 jdbc.properties，这样就可以在类中使用 @Value 注解来注入配置文件中的值。*/
@PropertySource("classpath:jdbc.properties") // 引入外部配置文件
public class JavaConfig {
    // 从 jdbc.properties 文件中读取对应 key 的值，并注入到成员变量中。
    @Value("${jdbc.url}")
    private String url;
    @Value("${jdbc.driver}")
    private String driver;
    @Value("${jdbc.username}")
    private String username;
    @Value("${jdbc.password}")
    private String password;

    // 向 IOC 容器注册一个 Bean，类型 DruidDataSource，Bean 名称是：dataSource
    // Spring 容器关闭时执行，调用该 Bean 的 close() 方法，dataSource.close()，关闭数据库连接池。
    // 没有声明作用域就是单例的，所有地方注入的都是同一个对象
    @Bean(destroyMethod = "close")
    public DruidDataSource dataSource() {
        // 创建数据源对象
        DruidDataSource dataSource = new DruidDataSource();
        // 设置数据库连接信息
        dataSource.setUrl(url);
        dataSource.setDriverClassName(driver);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        // Bean 实例对象
        return dataSource;
    }
    // Bean 作用域，每次获取 Bean 都会创建新对象
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @Bean // 先找容器里的 DataSource，自动注入
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        // 数据库操作工具类，简化 JDBC 操作
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        jdbcTemplate.setDataSource(dataSource);
        return jdbcTemplate;
    }
}