package com.example.restful.service;

import com.example.restful.dto.PostDto;
import com.example.restful.dto.PostRequestDto;
import com.example.restful.entity.Post;
import com.example.restful.exception.CustomValidationException;
import com.example.restful.exception.HandlerPostNotFoundException;
import com.example.restful.repository.PostRepository;
import com.example.restful.repository.UsersRepository;
import com.example.restful.util.MessageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    PostRepository postRepository;

    @Autowired
    MessageUtil messageUtil;


    public void checkContent(long id){
        Post post_old = postRepository.findById(id).orElse(null);
        if(post_old == null )  throw new CustomValidationException("등록된 내용이 없습니다.11");
    }

    public List<PostDto> list(String keyword, int page, int page_size){

        Pageable pageable = PageRequest.of(page - 1, page_size, Sort.by(Sort.Order.desc("id")));
        Page<Post> post;

        if (keyword != null && !keyword.trim().isEmpty()) {
            System.out.println("list 222");
            post = postRepository.findByTitleContaining(keyword, pageable);
        }else {
            System.out.println("list 333");
            post = postRepository.findAll(pageable);
        }

        List<PostDto> list = post.getContent().stream()
                .map(p ->PostDto.fromEntityPostDto(p))
                .collect(Collectors.toList());

        System.out.println("list 555");

        list.forEach(System.out::println);
        return list;
    }

    public long createPost(PostDto dto){
        Post post = dto.toEntity();

        long cnt = postRepository.save(post).getId();
        return cnt;
    }

    public PostDto read(long id){

        Post post = postRepository.findById(id)
                .orElseThrow(()->new CustomValidationException("등록된 내용이 없습니다.22"));

        PostDto postDto = PostDto.fromEntityPostDto(post);

        return postDto;
    }
    public long editPost(long id, PostDto dto){

        //게시물 체크
        checkContent(id);

        Post post = dto.toEntity();
        long cnt = postRepository.save(post).getId();
        return cnt;
    }
    public void deletePost(long id){
        
        //게시물 체크
        checkContent(id);

        postRepository.deleteById(id);

    }

}
