package com.example.restful.repository;

import org.springframework.stereotype.Repository;

@Repository
public class HelloRepository {

    public String getchGreeting(){
        return "안녕하세요! Respository 내용입니다.";
    }

}
