package com.example.restful.controller;

import com.example.restful.dto.PostDto;
import com.example.restful.dto.PostRequestDto;
import com.example.restful.entity.Post;
import com.example.restful.service.PostService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }


    @GetMapping("/posts")
    public ResponseEntity<List<PostDto>> list(@RequestParam(required = false) String keyword,
                                           @RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "10") int page_size){

        List<PostDto> postDto = postService.list(keyword, page, page_size);

        return ResponseEntity.ok().body(postDto);
    }


    @PostMapping("/posts")
    public ResponseEntity<String> create(@Valid @RequestBody PostDto dto){
        long cnt = postService.createPost(dto);
        return ResponseEntity.ok().body(cnt +"글을 정상적으로 등록 되었습니다.");
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<PostDto> read(@PathVariable long id,
                                       @RequestParam(required = false) String keyword,
                                       @RequestParam(defaultValue = "1") int page){

        PostDto postDto = postService.read(id);
        return ResponseEntity.ok().body(postDto);
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<String> edit(@PathVariable int id,
                                       @RequestBody PostDto dto){
        postService.editPost(id, dto);
        return ResponseEntity.ok().body("정상적으로 수정 되었습니다.");
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        postService.deletePost(id);
        return ResponseEntity.ok().body("정상적으로 삭제 되었습니다.");
    }


}
