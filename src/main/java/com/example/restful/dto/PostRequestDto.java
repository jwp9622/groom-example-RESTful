package com.example.restful.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRequestDto {

    @NotBlank(message = "제목을 입력하세요.")
    @Size(min=2, max=100, message="2자이상 100자 이하로 입력하세요")
    private String title;

    @NotBlank(message = "내용을 입력하세요.")
    private String content;

}
