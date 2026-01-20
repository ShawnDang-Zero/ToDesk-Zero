package com.todoapp.controller;

import com.todoapp.common.Result;
import com.todoapp.dto.TaskDTO;
import com.todoapp.entity.Task;
import com.todoapp.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 任务管理控制器
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Slf4j
@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@Validated
@CrossOrigin(origins = "*")
public class TaskController {
    
    private final TaskService taskService;
    
    /**
     * 创建新任务
     * 
     * @param taskDTO 任务数据传输对象
     * @return 创建的任务信息
     */
    @PostMapping
    public Result<TaskDTO> createTask(@Valid @RequestBody TaskDTO taskDTO) {
        log.info("接收创建任务请求，标题：{}", taskDTO.getTitle());
        
        try {
            TaskDTO createdTask = taskService.createTask(taskDTO);
            return Result.success("任务创建成功", createdTask);
        } catch (IllegalArgumentException e) {
            log.warn("创建任务失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.PARAM_ERROR.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("创建任务异常", e);
            return Result.error("创建任务失败");
        }
    }
    
    /**
     * 根据ID获取任务详情
     * 
     * @param id 任务ID
     * @return 任务详情
     */
    @GetMapping("/{id}")
    public Result<TaskDTO> getTaskById(@PathVariable @NotNull Long id) {
        log.info("接收获取任务详情请求，ID：{}", id);
        
        try {
            TaskDTO task = taskService.getTaskById(id);
            return Result.success(task);
        } catch (IllegalArgumentException e) {
            log.warn("获取任务详情失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.NOT_FOUND.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("获取任务详情异常", e);
            return Result.error("获取任务详情失败");
        }
    }
    
    /**
     * 更新任务信息
     * 
     * @param id 任务ID
     * @param taskDTO 任务数据传输对象
     * @return 更新后的任务信息
     */
    @PutMapping("/{id}")
    public Result<TaskDTO> updateTask(@PathVariable @NotNull Long id, 
                                     @Valid @RequestBody TaskDTO taskDTO) {
        log.info("接收更新任务请求，ID：{}，标题：{}", id, taskDTO.getTitle());
        
        try {
            TaskDTO updatedTask = taskService.updateTask(id, taskDTO);
            return Result.success("任务更新成功", updatedTask);
        } catch (IllegalArgumentException e) {
            log.warn("更新任务失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.PARAM_ERROR.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("更新任务异常", e);
            return Result.error("更新任务失败");
        }
    }
    
    /**
     * 删除任务
     *
     * @param id 任务ID
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteTask(@PathVariable @NotNull Long id) {
        log.info("接收删除任务请求，ID：{}", id);
        
        try {
            taskService.deleteTask(id);
            return Result.success("任务删除成功");
        } catch (IllegalArgumentException e) {
            log.warn("删除任务失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.NOT_FOUND.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("删除任务异常", e);
            return Result.error("删除任务失败");
        }
    }
    
    /**
     * 切换任务完成状态
     * 
     * @param id 任务ID
     * @return 更新后的任务信息
     */
    @PatchMapping("/{id}/toggle")
    public Result<TaskDTO> toggleTaskCompletion(@PathVariable @NotNull Long id) {
        log.info("接收切换任务状态请求，ID：{}", id);
        
        try {
            TaskDTO updatedTask = taskService.toggleTaskCompletion(id);
            return Result.success("任务状态切换成功", updatedTask);
        } catch (IllegalArgumentException e) {
            log.warn("切换任务状态失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.NOT_FOUND.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("切换任务状态异常", e);
            return Result.error("切换任务状态失败");
        }
    }
    
    /**
     * 获取所有任务列表
     * 
     * @param sortBy 排序方式（priority/dueDate/created）
     * @return 任务列表
     */
    @GetMapping
    public Result<List<TaskDTO>> getAllTasks(@RequestParam(defaultValue = "created") String sortBy) {
        log.info("接收获取所有任务请求，排序方式：{}", sortBy);
        
        try {
            List<TaskDTO> tasks = taskService.getAllTasks(sortBy);
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("获取任务列表异常", e);
            return Result.error("获取任务列表失败");
        }
    }
    
    /**
     * 根据项目分类获取任务列表
     * 
     * @param project 项目分类
     * @return 任务列表
     */
    @GetMapping("/project/{project}")
    public Result<List<TaskDTO>> getTasksByProject(@PathVariable Task.Project project) {
        log.info("接收获取项目任务请求，项目：{}", project);
        
        try {
            List<TaskDTO> tasks = taskService.getTasksByProject(project);
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("获取项目任务列表异常", e);
            return Result.error("获取项目任务列表失败");
        }
    }
    
    /**
     * 获取今日到期任务列表
     * 
     * @return 今日到期任务列表
     */
    @GetMapping("/today")
    public Result<List<TaskDTO>> getTodayTasks() {
        log.info("接收获取今日任务请求");
        
        try {
            List<TaskDTO> tasks = taskService.getTodayTasks();
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("获取今日任务列表异常", e);
            return Result.error("获取今日任务列表失败");
        }
    }
    
    /**
     * 获取过期任务列表
     * 
     * @return 过期任务列表
     */
    @GetMapping("/overdue")
    public Result<List<TaskDTO>> getOverdueTasks() {
        log.info("接收获取过期任务请求");
        
        try {
            List<TaskDTO> tasks = taskService.getOverdueTasks();
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("获取过期任务列表异常", e);
            return Result.error("获取过期任务列表失败");
        }
    }
    
    /**
     * 获取已完成任务列表
     * 
     * @return 已完成任务列表
     */
    @GetMapping("/completed")
    public Result<List<TaskDTO>> getCompletedTasks() {
        log.info("接收获取已完成任务请求");
        
        try {
            List<TaskDTO> tasks = taskService.getCompletedTasks();
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("获取已完成任务列表异常", e);
            return Result.error("获取已完成任务列表失败");
        }
    }
    
    /**
     * 搜索任务
     * 
     * @param keyword 搜索关键词
     * @param project 项目分类（可选）
     * @return 匹配的任务列表
     */
    @GetMapping("/search")
    public Result<List<TaskDTO>> searchTasks(@RequestParam String keyword,
                                           @RequestParam(required = false) Task.Project project) {
        log.info("接收搜索任务请求，关键词：{}，项目：{}", keyword, project);
        
        try {
            List<TaskDTO> tasks = taskService.searchTasks(keyword, project);
            return Result.success(tasks);
        } catch (Exception e) {
            log.error("搜索任务异常", e);
            return Result.error("搜索任务失败");
        }
    }
    
    /**
     * 获取任务统计信息
     * 
     * @return 任务统计信息
     */
    @GetMapping("/statistics")
    public Result<TaskService.TaskStatistics> getTaskStatistics() {
        log.info("接收获取任务统计请求");
        
        try {
            TaskService.TaskStatistics statistics = taskService.getTaskStatistics();
            return Result.success(statistics);
        } catch (Exception e) {
            log.error("获取任务统计异常", e);
            return Result.error("获取任务统计失败");
        }
    }
    
    /**
     * 创建重复任务
     * 
     * @param id 原任务ID
     * @return 新创建的重复任务
     */
    @PostMapping("/{id}/repeat")
    public Result<TaskDTO> createRepeatTask(@PathVariable @NotNull Long id) {
        log.info("接收创建重复任务请求，原任务ID：{}", id);
        
        try {
            TaskDTO repeatTask = taskService.createRepeatTask(id);
            return Result.success("重复任务创建成功", repeatTask);
        } catch (IllegalArgumentException e) {
            log.warn("创建重复任务失败：{}", e.getMessage());
            return Result.error(Result.ResultCode.PARAM_ERROR.getCode(), e.getMessage());
        } catch (Exception e) {
            log.error("创建重复任务异常", e);
            return Result.error("创建重复任务失败");
        }
    }
}