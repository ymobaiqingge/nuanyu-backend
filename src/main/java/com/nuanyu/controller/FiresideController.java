package com.nuanyu.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.nuanyu.common.Result;
import com.nuanyu.dto.ReplyDTO;
import com.nuanyu.dto.TopicPublishDTO;
import com.nuanyu.entity.Reply;
import com.nuanyu.entity.Topic;
import com.nuanyu.entity.User;
import com.nuanyu.mapper.UserMapper;
import com.nuanyu.service.FiresideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 围炉话 Controller
 */
@RestController
@RequestMapping("/api/fireside")
public class FiresideController {
    
    @Autowired
    private FiresideService firesideService;
    
    @Autowired
    private UserMapper userMapper;
    
    /**
     * 获取话题列表
     */
    @GetMapping("/topics")
    public Result<List<Topic>> listTopics(
            @RequestParam(required = false) String tag,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        
        com.baomidou.mybatisplus.extension.plugins.pagination.Page<Topic> pageParam = 
            new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>(page, size);
        
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Topic> wrapper = 
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        
        if (tag != null && !tag.isEmpty() && !"全部".equals(tag)) {
            wrapper.eq(Topic::getTag, tag);
        }
        
        wrapper.orderByDesc(Topic::getCreateTime);
        
        com.baomidou.mybatisplus.extension.plugins.pagination.Page<Topic> result = 
            firesideService.page(pageParam, wrapper);
        
        return Result.success(result.getRecords());
    }
    
    /**
     * 发布话题
     */
    @PostMapping("/topics")
    public Result<Topic> publishTopic(@Validated @RequestBody TopicPublishDTO dto) {
        // 检查登录
        if (!StpUtil.isLogin()) {
            return Result.error(401, "请先登录");
        }
        
        Long userId = StpUtil.getLoginIdAsLong();
        User user = userMapper.selectById(userId);
        String nickname = user != null && user.getNickname() != null ? user.getNickname() : user.getUsername();
        
        Topic topic = firesideService.publishTopic(dto, userId, nickname);
        return Result.success(topic);
    }
    
    /**
     * 获取话题详情
     */
    @GetMapping("/topics/{id}")
    public Result<Map<String, Object>> getTopicDetail(@PathVariable Long id) {
        Topic topic = firesideService.getTopicDetail(id);
        if (topic == null) {
            return Result.error(404, "话题不存在");
        }
        
        List<Reply> replies = firesideService.getReplies(id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("topic", topic);
        result.put("replies", replies);
        
        return Result.success(result);
    }
    
    /**
     * 回复话题
     */
    @PostMapping("/topics/{id}/replies")
    public Result<Reply> replyTopic(
            @PathVariable Long id,
            @Validated @RequestBody ReplyDTO dto) {
        
        // 检查登录
        if (!StpUtil.isLogin()) {
            return Result.error(401, "请先登录");
        }
        
        Long userId = StpUtil.getLoginIdAsLong();
        User user = userMapper.selectById(userId);
        String nickname = user != null && user.getNickname() != null ? user.getNickname() : user.getUsername();
        
        Reply reply = firesideService.replyTopic(id, dto, userId, nickname);
        return Result.success(reply);
    }
    
    /**
     * 删除话题
     */
    @DeleteMapping("/topics/{id}")
    public Result<Boolean> deleteTopic(@PathVariable Long id) {
        // 检查登录
        if (!StpUtil.isLogin()) {
            return Result.error(401, "请先登录");
        }
        
        Long userId = StpUtil.getLoginIdAsLong();
        
        try {
            boolean result = firesideService.deleteTopic(id, userId);
            return Result.success(result);
        } catch (RuntimeException e) {
            return Result.error(403, e.getMessage());
        }
    }
    
    /**
     * 删除回复
     */
    @DeleteMapping("/replies/{id}")
    public Result<Boolean> deleteReply(@PathVariable Long id) {
        // 检查登录
        if (!StpUtil.isLogin()) {
            return Result.error(401, "请先登录");
        }
        
        Long userId = StpUtil.getLoginIdAsLong();
        
        try {
            boolean result = firesideService.deleteReply(id, userId);
            return Result.success(result);
        } catch (RuntimeException e) {
            return Result.error(403, e.getMessage());
        }
    }
}
