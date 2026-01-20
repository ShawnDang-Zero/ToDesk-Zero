package com.todoapp.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 应用启动信息打印器
 * 在应用启动完成后打印有用的系统信息
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Slf4j
@Component
public class StartupInfoPrinter {
    
    private final Environment environment;
    
    @Value("${server.port:8080}")
    private String serverPort;
    
    @Value("${server.servlet.context-path:/api}")
    private String contextPath;
    
    @Value("${spring.application.name:todo-backend}")
    private String applicationName;
    
    public StartupInfoPrinter(Environment environment) {
        this.environment = environment;
    }
    
    /**
     * 应用启动完成事件监听器
     * 
     * @param event 应用就绪事件
     */
    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(ApplicationReadyEvent event) {
        printStartupInfo();
    }
    
    /**
     * 打印启动信息
     */
    private void printStartupInfo() {
        try {
            String hostAddress = InetAddress.getLocalHost().getHostAddress();
            String hostName = InetAddress.getLocalHost().getHostName();
            String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            // 获取活动的配置文件
            String[] activeProfiles = environment.getActiveProfiles();
            String profiles = activeProfiles.length > 0 ? String.join(", ", activeProfiles) : "default";
            
            // 构建启动信息
            StringBuilder info = new StringBuilder();
            info.append("\n");
            info.append("╔════════════════════════════════════════════════════════════════════════════════╗\n");
            info.append("║                          🎉 应用启动成功！系统已就绪                            ║\n");
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append(String.format("║  📱 应用名称: %-30s                                    ║\n", applicationName));
            info.append(String.format("║  🖥️  主机名称: %-30s                                    ║\n", hostName));
            info.append(String.format("║  🌐 本地地址: %-30s                                    ║\n", hostAddress));
            info.append(String.format("║  📡 服务端口: %-30s                                    ║\n", serverPort));
            info.append(String.format("║  🛣️  上下文路径: %-30s                                  ║\n", contextPath));
            info.append(String.format("║  ⚙️  活动配置: %-30s                                    ║\n", profiles));
            info.append(String.format("║  ⏰ 启动时间: %-30s                                    ║\n", currentTime));
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append("║                              🔗 快速访问链接                                   ║\n");
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append(String.format("║  🏠 本地访问: http://localhost:%s%s                                      ║\n", serverPort, contextPath));
            info.append(String.format("║  🌍 网络访问: http://%s:%s%s                                   ║\n", hostAddress, serverPort, contextPath));
            info.append(String.format("║  📊 统计接口: http://localhost:%s%s/tasks/statistics                     ║\n", serverPort, contextPath));
            info.append(String.format("║  📝 任务接口: http://localhost:%s%s/tasks                               ║\n", serverPort, contextPath));
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append("║                              📋 API接口列表                                    ║\n");
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append("║  GET    /tasks                    - 获取所有任务                              ║\n");
            info.append("║  POST   /tasks                    - 创建新任务                                ║\n");
            info.append("║  GET    /tasks/{id}               - 获取任务详情                              ║\n");
            info.append("║  PUT    /tasks/{id}               - 更新任务信息                              ║\n");
            info.append("║  DELETE /tasks/{id}               - 删除任务                                  ║\n");
            info.append("║  PATCH  /tasks/{id}/toggle        - 切换任务状态                              ║\n");
            info.append("║  GET    /tasks/today              - 获取今日任务                              ║\n");
            info.append("║  GET    /tasks/overdue            - 获取过期任务                              ║\n");
            info.append("║  GET    /tasks/completed          - 获取已完成任务                            ║\n");
            info.append("║  GET    /tasks/statistics         - 获取任务统计                              ║\n");
            info.append("║  GET    /tasks/search             - 搜索任务                                  ║\n");
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append("║                              💡 开发提示                                      ║\n");
            info.append("╠════════════════════════════════════════════════════════════════════════════════╣\n");
            info.append("║  🔧 修改代码后会自动重启 (Spring Boot DevTools)                               ║\n");
            info.append("║  📖 查看日志: tail -f logs/application.log                                   ║\n");
            info.append("║  🛑 停止服务: Ctrl + C                                                        ║\n");
            info.append("║  🔍 调试模式: 已启用详细SQL日志                                               ║\n");
            info.append("╚════════════════════════════════════════════════════════════════════════════════╝\n");
            
            // 使用INFO级别输出，确保在生产环境也能看到
            log.info(info.toString());
            
            // 额外的控制台输出，使用System.out确保一定能看到
            System.out.println("\n🚀 智能待办事项管理系统后端服务启动完成！");
            System.out.println("📍 访问地址: http://localhost:" + serverPort + contextPath);
            System.out.println("📊 统计接口: http://localhost:" + serverPort + contextPath + "/tasks/statistics");
            System.out.println("⏰ 启动时间: " + currentTime);
            System.out.println("🎯 系统已就绪，等待客户端连接...\n");
            
        } catch (UnknownHostException e) {
            log.warn("无法获取主机信息: {}", e.getMessage());
            System.out.println("\n🚀 智能待办事项管理系统后端服务启动完成！");
            System.out.println("📍 访问地址: http://localhost:" + serverPort + contextPath);
            System.out.println("🎯 系统已就绪，等待客户端连接...\n");
        }
    }
}