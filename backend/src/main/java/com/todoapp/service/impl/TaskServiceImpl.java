package com.todoapp.service.impl;

import com.todoapp.dto.TaskDTO;
import com.todoapp.entity.Task;
import com.todoapp.mapper.TaskMapper;
import com.todoapp.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 任务服务实现类
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class TaskServiceImpl implements TaskService {
    
    private final TaskMapper taskMapper;
    
    /**
     * 创建新任务
     * 
     * @param taskDTO 任务数据传输对象
     * @return 创建的任务DTO
     */
    @Override
    public TaskDTO createTask(TaskDTO taskDTO) {
        log.info("开始创建任务，标题：{}", taskDTO.getTitle());
        
        // 参数校验
        if (!StringUtils.hasText(taskDTO.getTitle())) {
            throw new IllegalArgumentException("任务标题不能为空");
        }
        
        // 转换为实体并保存
        Task task = taskDTO.toEntity();
        taskMapper.insert(task);
        
        log.info("任务创建成功，ID：{}，标题：{}", task.getId(), task.getTitle());
        return new TaskDTO(task);
    }
    
    /**
     * 根据ID获取任务详情
     * 
     * @param id 任务ID
     * @return 任务DTO
     */
    @Override
    @Transactional(readOnly = true)
    public TaskDTO getTaskById(Long id) {
        log.debug("查询任务详情，ID：{}", id);
        
        Task task = taskMapper.selectById(id);
        if (task == null) {
            throw new IllegalArgumentException("任务不存在，ID：" + id);
        }
        
        return new TaskDTO(task);
    }
    
    /**
     * 更新任务信息
     * 
     * @param id 任务ID
     * @param taskDTO 任务数据传输对象
     * @return 更新后的任务DTO
     */
    @Override
    public TaskDTO updateTask(Long id, TaskDTO taskDTO) {
        log.info("开始更新任务，ID：{}，标题：{}", id, taskDTO.getTitle());
        
        // 查找现有任务
        Task existingTask = taskMapper.selectById(id);
        if (existingTask == null) {
            throw new IllegalArgumentException("任务不存在，ID：" + id);
        }
        
        // 更新任务信息
        taskDTO.updateEntity(existingTask);
        
        // 保存更新
        taskMapper.updateById(existingTask);
        
        log.info("任务更新成功，ID：{}，标题：{}", existingTask.getId(), existingTask.getTitle());
        return new TaskDTO(existingTask);
    }
    
    /**
     * 删除任务
     * 
     * @param id 任务ID
     */
    @Override
    public void deleteTask(Long id) {
        log.info("开始删除任务，ID：{}", id);
        
        // 检查任务是否存在
        if (taskMapper.selectById(id) == null) {
            throw new IllegalArgumentException("任务不存在，ID：" + id);
        }
        
        taskMapper.deleteById(id);
        log.info("任务删除成功，ID：{}", id);
    }
    
    /**
     * 切换任务完成状态
     * 
     * @param id 任务ID
     * @return 更新后的任务DTO
     */
    @Override
    public TaskDTO toggleTaskCompletion(Long id) {
        log.info("切换任务完成状态，ID：{}", id);
        
        Task task = taskMapper.selectById(id);
        if (task == null) {
            throw new IllegalArgumentException("任务不存在，ID：" + id);
        }
        
        // 切换完成状态
        task.setCompleted(!task.getCompleted());
        task.setUpdatedAt(LocalDateTime.now());
        
        taskMapper.updateById(task);
        
        log.info("任务状态切换成功，ID：{}，完成状态：{}", task.getId(), task.getCompleted());
        return new TaskDTO(task);
    }
    
    /**
     * 获取所有任务列表
     * 
     * @param sortBy 排序方式（priority/dueDate/created）
     * @return 任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> getAllTasks(String sortBy) {
        log.debug("查询所有任务，排序方式：{}", sortBy);
        
        List<Task> tasks;
        
        switch (sortBy) {
            case "priority":
                tasks = taskMapper.selectAllByPriorityOrder();
                break;
            case "dueDate":
                tasks = taskMapper.selectAllByDueDateOrder();
                break;
            case "created":
            default:
                tasks = taskMapper.selectByCompleted(false);
                break;
        }
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 根据项目分类获取任务列表
     * 
     * @param project 项目分类
     * @return 任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> getTasksByProject(Task.Project project) {
        log.debug("查询项目任务，项目：{}", project);
        
        List<Task> tasks = taskMapper.selectByProject(project);
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取今日到期任务列表
     * 
     * @return 今日到期任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> getTodayTasks() {
        log.debug("查询今日到期任务");
        
        LocalDateTime startOfDay = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime endOfDay = LocalDateTime.now().with(LocalTime.MAX);
        
        List<Task> tasks = taskMapper.selectTodayTasks(startOfDay, endOfDay);
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取过期任务列表
     * 
     * @return 过期任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> getOverdueTasks() {
        log.debug("查询过期任务");
        
        List<Task> tasks = taskMapper.selectOverdueTasks(LocalDateTime.now());
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取已完成任务列表
     * 
     * @return 已完成任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> getCompletedTasks() {
        log.debug("查询已完成任务");
        
        List<Task> tasks = taskMapper.selectByCompleted(true);
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 搜索任务
     * 
     * @param keyword 搜索关键词
     * @param project 项目分类（可选）
     * @return 匹配的任务DTO列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<TaskDTO> searchTasks(String keyword, Task.Project project) {
        log.debug("搜索任务，关键词：{}，项目：{}", keyword, project);
        
        if (!StringUtils.hasText(keyword)) {
            return null;
        }
        
        List<Task> tasks;
        if (project != null) {
            tasks = taskMapper.searchTasksByProject(project, keyword);
        } else {
            tasks = taskMapper.searchTasks(keyword);
        }
        
        return tasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取任务统计信息
     * 
     * @return 任务统计信息
     */
    @Override
    @Transactional(readOnly = true)
    public TaskStatistics getTaskStatistics() {
        log.debug("查询任务统计信息");
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfDay = now.with(LocalTime.MIN);
        LocalDateTime endOfDay = now.with(LocalTime.MAX);
        
        // 统计各类任务数量
        List<Task> allTasks = taskMapper.selectAll();
        Long totalTasks = (long) allTasks.size();
        Long completedTasks = taskMapper.countByCompleted(true);
        Long todayTasks = taskMapper.countTodayTasks(startOfDay, endOfDay);
        Long overdueTasks = taskMapper.countOverdueTasks(now);
        Long inboxTasks = taskMapper.countByProjectAndCompleted(Task.Project.INBOX, false);
        Long workTasks = taskMapper.countByProjectAndCompleted(Task.Project.WORK, false);
        Long personalTasks = taskMapper.countByProjectAndCompleted(Task.Project.PERSONAL, false);
        
        return new TaskStatistics(totalTasks, completedTasks, todayTasks, overdueTasks,
                inboxTasks, workTasks, personalTasks);
    }
    
    /**
     * 处理重复任务
     * 创建下一个重复任务实例
     * 
     * @param taskId 原任务ID
     * @return 新创建的重复任务DTO
     */
    @Override
    public TaskDTO createRepeatTask(Long taskId) {
        log.info("创建重复任务，原任务ID：{}", taskId);
        
        Task originalTask = taskMapper.selectById(taskId);
        if (originalTask == null) {
            throw new IllegalArgumentException("原任务不存在，ID：" + taskId);
        }
        
        // 检查是否为重复任务
        if (originalTask.getRepeatType() == Task.RepeatType.NONE) {
            throw new IllegalArgumentException("该任务不是重复任务");
        }
        
        // 创建新的重复任务
        Task newTask = new Task();
        newTask.setTitle(originalTask.getTitle());
        newTask.setDescription(originalTask.getDescription());
        newTask.setPriority(originalTask.getPriority());
        newTask.setProject(originalTask.getProject());
        newTask.setRepeatType(originalTask.getRepeatType());
        newTask.setCompleted(false);
        
        // 计算新的截止日期
        if (originalTask.getDueDate() != null) {
            LocalDateTime newDueDate = calculateNextDueDate(originalTask.getDueDate(), originalTask.getRepeatType());
            newTask.setDueDate(newDueDate);
        }
        
        taskMapper.insert(newTask);
        
        log.info("重复任务创建成功，新任务ID：{}，标题：{}", newTask.getId(), newTask.getTitle());
        return new TaskDTO(newTask);
    }
    
    /**
     * 计算下一个截止日期
     * 
     * @param currentDueDate 当前截止日期
     * @param repeatType 重复类型
     * @return 下一个截止日期
     */
    private LocalDateTime calculateNextDueDate(LocalDateTime currentDueDate, Task.RepeatType repeatType) {
        switch (repeatType) {
            case DAILY:
                return currentDueDate.plusDays(1);
            case WEEKLY:
                return currentDueDate.plusWeeks(1);
            case MONTHLY:
                return currentDueDate.plusMonths(1);
            default:
                return currentDueDate;
        }
    }
}