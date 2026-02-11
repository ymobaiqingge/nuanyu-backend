package com.nuanyu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 回复话题 DTO
 */
@Data
public class ReplyDTO {
    
    @NotBlank(message = "回复内容不能为空")
    @Size(max = 1000, message = "回复不能超过1000字")
    private String content;
}
