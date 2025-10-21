package com.example.restful.controller;

import com.example.restful.dto.UsersDto;
import com.example.restful.service.UsersService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestUsersController {

    @Autowired
    UsersService usersService;

    @Autowired
    MessageSource messageSource;

    //목록
    @GetMapping("/api/users")
    public ResponseEntity<List<UsersDto>> list(){

        List<UsersDto> list = usersService.list();
        return ResponseEntity.ok(list);
    }
    
    //등록
    @PostMapping("/api/users")
    public ResponseEntity<String> register(@Valid @RequestBody UsersDto helloDto){

        usersService.register(helloDto);
        return ResponseEntity.status(201).body("게시글이 등록되었습니다.");
    }
    
    //수정
    @PatchMapping("/api/users")
    public ResponseEntity<UsersDto> edit(@Valid @RequestBody UsersDto helloDto){
        usersService.edit(helloDto);
        return ResponseEntity.ok().build();
    }
    
    //삭제
    @DeleteMapping("/api/users")
    public ResponseEntity<?> delete(long id){
        usersService.delete(id);
        return ResponseEntity.ok().build();
    }
}
