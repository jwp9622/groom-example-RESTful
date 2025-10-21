package com.example.restful.service;

import com.example.restful.dto.UsersDto;

import java.util.List;

public interface UsersService {
    List<UsersDto> list();
    UsersDto register(UsersDto dto);
    UsersDto read(long id);
    UsersDto edit(UsersDto dto);
    UsersDto delete(long id);
}
