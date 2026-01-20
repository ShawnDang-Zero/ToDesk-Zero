package com.todoapp.mapper;

import com.todoapp.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务数据访问接口
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-20
 */
@Mapper
public interface TaskMapper {

    /**
     * 查询所有任务
     * 
     * @return 任务列表
     */
    List<Task> selectAll();

    /**
     * 根据ID查询任务
     * 
     * @param id 任务ID
     * @return 任务对象
     */
    Task selectById(@Param("id") Long id);

    /**
     * 插入任务
     * 
     * @param task 任务对象
     * @return 影响行数
     */
    int insert(Task task);

    /**
     * 根据ID更新任务
     * 
     * @param task 任务对象
     * @return 影响行数
     */
    int updateById(Task task);

    /**
     * 根据ID删除任务
     * 
     * @param id 任务ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 根据项目分类查询任务列表
     * 
     * @param project 项目分类
     * @return 任务列表
     */
    List<Task> selectByProject(@Param("project") Task.Project project);

    /**
     * 根据完成状态查询任务列表
     * 
     * @param completed 完成状态
     * @return 任务列表
     */
    List<Task> selectByCompleted(@Param("completed") Boolean completed);

    /**
     * 根据项目分类和完成状态查询任务列表
     * 
     * @param project 项目分类
     * @param completed 完成状态
     * @return 任务列表
     */
    List<Task> selectByProjectAndCompleted(@Param("project") Task.Project project, @Param("completed") Boolean completed);

    /**
     * 查询今日到期的任务
     * 
     * @param startOfDay 今日开始时间
     * @param endOfDay 今日结束时间
     * @return 今日到期任务列表
     */
    List<Task> selectTodayTasks(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    /**
     * 查询过期任务
     * 
     * @param now 当前时间
     * @return 过期任务列表
     */
    List<Task> selectOverdueTasks(@Param("now") LocalDateTime now);

    /**
     * 根据优先级排序查询所有未完成任务
     * 
     * @return 按优先级排序的未完成任务列表
     */
    List<Task> selectAllByPriorityOrder();

    /**
     * 根据截止日期排序查询所有未完成任务
     * 
     * @return 按截止日期排序的未完成任务列表
     */
    List<Task> selectAllByDueDateOrder();

    /**
     * 根据创建时间排序查询所有任务
     * 
     * @return 按创建时间排序的任务列表
     */
    List<Task> selectAllByCreatedOrder();

    /**
     * 全文搜索任务
     * 
     * @param keyword 搜索关键词
     * @return 匹配的任务列表
     */
    List<Task> searchTasks(@Param("keyword") String keyword);

    /**
     * 根据项目分类搜索任务
     * 
     * @param project 项目分类
     * @param keyword 搜索关键词
     * @return 匹配的任务列表
     */
    List<Task> searchTasksByProject(@Param("project") Task.Project project, @Param("keyword") String keyword);

    /**
     * 统计各项目分类的任务数量
     * 
     * @param project 项目分类
     * @param completed 完成状态
     * @return 任务数量
     */
    Long countByProjectAndCompleted(@Param("project") Task.Project project, @Param("completed") Boolean completed);

    /**
     * 根据完成状态统计任务数量
     * 
     * @param completed 完成状态
     * @return 任务数量
     */
    Long countByCompleted(@Param("completed") Boolean completed);

    /**
     * 统计今日到期任务数量
     * 
     * @param startOfDay 今日开始时间
     * @param endOfDay 今日结束时间
     * @return 今日到期任务数量
     */
    Long countTodayTasks(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);

    /**
     * 统计过期任务数量
     * 
     * @param now 当前时间
     * @return 过期任务数量
     */
    Long countOverdueTasks(@Param("now") LocalDateTime now);

    /**
     * 查询需要重复的任务
     * 
     * @param repeatType 重复类型
     * @param completed 完成状态
     * @return 需要重复的任务列表
     */
    List<Task> selectByRepeatTypeAndCompleted(@Param("repeatType") Task.RepeatType repeatType, @Param("completed") Boolean completed);
}