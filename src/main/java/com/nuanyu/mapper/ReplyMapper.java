package com.nuanyu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nuanyu.entity.Reply;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 回复 Mapper
 */
@Mapper
public interface ReplyMapper extends BaseMapper<Reply> {
    
    /**
     * 根据话题ID查询回复列表
     */
    List<Reply> selectByTopicId(Long topicId);
}
