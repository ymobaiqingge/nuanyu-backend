package com.nuanyu.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 围炉话题实体
 */
@Data
@TableName("topic")
public class Topic {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /**
     * 标题
     */
    private String title;
    
    /**
     * 内容
     */
    private String content;
    
    /**
     * 作者ID
     */
    private Long authorId;
    
    /**
     * 作者昵称
     */
    private String authorName;
    
    /**
     * 标签：生活/心情/读书/树洞/闲聊
     */
    private String tag;
    
    /**
     * 回复数
     */
    private Integer repliesCount;
    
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
     * 更新时间
     */
    private LocalDateTime updateTime;
    
    /**
     * 获取热度文本
     */
    public String getHeatText() {
        if (repliesCount == null) return "微热";
        if (repliesCount > 50) return "很暖";
        if (repliesCount > 30) return "温暖";
        if (repliesCount > 15) return "温热";
        return "微热";
    }
    
    /**
     * 获取模糊时间
     */
    public String getSoftTime() {
        if (createTime == null) return "刚刚";
        
        LocalDateTime now = LocalDateTime.now();
        java.time.temporal.ChronoUnit.HOURS.between(createTime, now);
        
        long hours = java.time.temporal.ChronoUnit.HOURS.between(createTime, now);
        long days = java.time.temporal.ChronoUnit.DAYS.between(createTime, now);
        
        if (hours < 1) return "刚刚";
        if (hours < 6) return "几小时前";
        if (hours < 12) return "上午";
        if (hours < 18) return "下午";
        if (hours < 24) return "傍晚";
        if (days == 1) return "昨天";
        if (days == 2) return "前天";
        if (days < 7) return days + "天前";
        if (days < 30) return "几周前";
        return "很久前";
    }
}
