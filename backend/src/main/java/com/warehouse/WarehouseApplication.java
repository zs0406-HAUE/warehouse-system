package com.warehouse;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 仓库管理系统 启动类
 *
 * @author warehouse
 */
@SpringBootApplication
@MapperScan("com.warehouse.mapper")
public class WarehouseApplication {

    public static void main(String[] args) {
        SpringApplication.run(WarehouseApplication.class, args);
        System.out.println("======================================");
        System.out.println("  仓库管理系统后端启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("======================================");
    }
}
