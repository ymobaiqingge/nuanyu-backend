package com.nuanyu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 发布话题 DTO
 */
@Data
public class TopicPublishDTO {
    
    @NotBlank(message = "标题不能为空")
    @Size(max = 200, message = "标题不能超过200字")
    private String title;
    
    @Size(max = 2000, message = "内容不能超过2000字")
    private String content;
    
    private String tag;
}
