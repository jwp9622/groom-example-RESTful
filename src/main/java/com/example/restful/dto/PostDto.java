package com.example.restful.dto;

import com.example.restful.entity.Post;
import com.example.restful.entity.Users;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {
    
    private Long id;

    @NotNull(message = "제목을 입력하세요")
    private String title;

    @NotNull(message = "내용을 입력하세요")
    private String content;

    public Post toEntity(){
        return new Post(id, title, content);
    }
    public static PostDto fromEntityPostDto(Post post){
        return new PostDto(post.getId(), post.getTitle(), post.getContent());
    }
}
