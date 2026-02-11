package com.nuanyu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nuanyu.entity.Topic;
import org.apache.ibatis.annotations.Mapper;

/**
 * 话题 Mapper
 */
@Mapper
public interface TopicMapper extends BaseMapper<Topic> {
}
