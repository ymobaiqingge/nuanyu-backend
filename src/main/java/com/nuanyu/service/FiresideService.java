package com.nuanyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.nuanyu.dto.ReplyDTO;
import com.nuanyu.dto.TopicPublishDTO;
import com.nuanyu.entity.Reply;
import com.nuanyu.entity.Topic;

import java.util.List;

/**
 * 围炉话 Service 接口
 */
public interface FiresideService extends IService<Topic> {
    
    /**
     * 发布话题
     */
    Topic publishTopic(TopicPublishDTO dto, Long userId, String nickname);
    
    /**
     * 获取话题详情（含回复列表）
     */
    Topic getTopicDetail(Long topicId);
    
    /**
     * 获取话题的回复列表
     */
    List<Reply> getReplies(Long topicId);
    
    /**
     * 回复话题
     */
    Reply replyTopic(Long topicId, ReplyDTO dto, Long userId, String nickname);
    
    /**
     * 删除话题（仅作者可操作）
     */
    boolean deleteTopic(Long topicId, Long userId);
    
    /**
     * 删除回复（仅作者可操作）
     */
    boolean deleteReply(Long replyId, Long userId);
}
