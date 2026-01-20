package com.todoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 智能待办事项管理系统启动类
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@SpringBootApplication
public class TodoBackendApplication {
    
    /**
     * 应用程序入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(TodoBackendApplication.class, args);
    }
}