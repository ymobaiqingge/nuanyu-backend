package com.nuanyu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nuanyu.dto.ReplyDTO;
import com.nuanyu.dto.TopicPublishDTO;
import com.nuanyu.entity.Reply;
import com.nuanyu.entity.Topic;
import com.nuanyu.mapper.ReplyMapper;
import com.nuanyu.mapper.TopicMapper;
import com.nuanyu.service.FiresideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

/**
 * 围炉话 Service 实现
 */
@Service
public class FiresideServiceImpl extends ServiceImpl<TopicMapper, Topic> implements FiresideService {
    
    @Autowired
    private ReplyMapper replyMapper;
    
    // 允许的tag列表
    private static final List<String> ALLOWED_TAGS = Arrays.asList("生活", "心情", "读书", "树洞", "闲聊");
    
    @Override
    @Transactional
    public Topic publishTopic(TopicPublishDTO dto, Long userId, String nickname) {
        Topic topic = new Topic();
        topic.setTitle(dto.getTitle());
        topic.setContent(dto.getContent());
        topic.setAuthorId(userId);
        topic.setAuthorName(nickname);
        
        // 验证并设置tag
        String tag = dto.getTag();
        if (tag == null || !ALLOWED_TAGS.contains(tag)) {
            tag = "闲聊";
        }
        topic.setTag(tag);
        topic.setRepliesCount(0);
        
        save(topic);
        return topic;
    }
    
    @Override
    public Topic getTopicDetail(Long topicId) {
        return getById(topicId);
    }
    
    @Override
    public List<Reply> getReplies(Long topicId) {
        LambdaQueryWrapper<Reply> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Reply::getTopicId, topicId)
               .orderByAsc(Reply::getCreateTime);
        return replyMapper.selectList(wrapper);
    }
    
    @Override
    @Transactional
    public Reply replyTopic(Long topicId, ReplyDTO dto, Long userId, String nickname) {
        // 检查话题是否存在
        Topic topic = getById(topicId);
        if (topic == null) {
            throw new RuntimeException("话题不存在");
        }
        
        // 创建回复
        Reply reply = new Reply();
        reply.setTopicId(topicId);
        reply.setAuthorId(userId);
        reply.setAuthorName(nickname);
        reply.setContent(dto.getContent());
        replyMapper.insert(reply);
        
        // 更新话题回复数
        topic.setRepliesCount(topic.getRepliesCount() + 1);
        updateById(topic);
        
        return reply;
    }
    
    @Override
    @Transactional
    public boolean deleteTopic(Long topicId, Long userId) {
        Topic topic = getById(topicId);
        if (topic == null) {
            return false;
        }
        
        // 只能删除自己的话题
        if (!topic.getAuthorId().equals(userId)) {
            throw new RuntimeException("只能删除自己的话题");
        }
        
        // 删除话题（软删除）
        boolean result = removeById(topicId);
        
        // 同时删除该话题下的所有回复
        if (result) {
            LambdaQueryWrapper<Reply> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Reply::getTopicId, topicId);
            replyMapper.delete(wrapper);
        }
        
        return result;
    }
    
    @Override
    @Transactional
    public boolean deleteReply(Long replyId, Long userId) {
        Reply reply = replyMapper.selectById(replyId);
        if (reply == null) {
            return false;
        }
        
        // 只能删除自己的回复
        if (!reply.getAuthorId().equals(userId)) {
            throw new RuntimeException("只能删除自己的回复");
        }
        
        // 删除回复
        int result = replyMapper.deleteById(replyId);
        
        // 更新话题回复数
        if (result > 0) {
            Topic topic = getById(reply.getTopicId());
            if (topic != null && topic.getRepliesCount() > 0) {
                topic.setRepliesCount(topic.getRepliesCount() - 1);
                updateById(topic);
            }
        }
        
        return result > 0;
    }
}
