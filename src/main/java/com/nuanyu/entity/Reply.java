package com.nuanyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 围炉回复实体
 */
@Data
@TableName("reply")
public class Reply {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 话题ID
     */
    private Long topicId;
    
    /**
     * 作者ID
     */
    private Long authorId;
    
    /**
     * 作者昵称
     */
    private String authorName;
    
    /**
     * 回复内容
     */
    private String content;
    
    /**
     * 是否删除（0-正常 1-已删除）
     */
    @TableLogic
    private Integer deleted;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 获取模糊时间
     */
    public String getSoftTime() {
        if (createTime == null) return "刚刚";
        
        long hours = java.time.temporal.ChronoUnit.HOURS.between(createTime, LocalDateTime.now());
        long days = java.time.temporal.ChronoUnit.DAYS.between(createTime, LocalDateTime.now());
        
        if (hours < 1) return "刚刚";
        if (hours < 6) return "几小时前";
        if (hours < 12) return "上午";
        if (hours < 18) return "下午";
        if (hours < 24) return "傍晚";
        if (days == 1) return "昨天";
        if (days == 2) return "前天";
        return "几天前";
    }
}
