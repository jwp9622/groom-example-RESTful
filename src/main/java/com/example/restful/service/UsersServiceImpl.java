package com.example.restful.service;

import com.example.restful.dto.UsersDto;
import com.example.restful.entity.Users;
import com.example.restful.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    UsersRepository usersRepository;


    @Override
    public List<UsersDto> list() {

        List<Users> list = usersRepository.findAll();

        List<UsersDto> dto = list.stream()
                .map(hello ->new UsersDto(hello))
                .collect(Collectors.toList());

        return dto;
    }

    @Override
    public UsersDto register(UsersDto dto) {

        Users hello = dto.toEntity();
        Users saved = usersRepository.save(hello);

        UsersDto target = dto.fromEntity(saved);

        return target;
    }

    @Override
    public UsersDto read(long id) {

        Users hello = usersRepository.findById(id).orElse(null);
        if(hello == null){
            return null;
        }

        UsersDto helloDto = new UsersDto();
        UsersDto target = helloDto.fromEntity(hello);

        return target;
    }

    @Override
    public UsersDto edit(UsersDto dto) {

        Users hello = usersRepository.findById(dto.getId()).orElse(null);
        if(hello == null){
            return null;
        }

        Users entity = dto.toEntity();
        Users saved = usersRepository.save(entity);

        UsersDto target = dto.fromEntity(saved);

        return target;
    }

    @Override
    public UsersDto delete(long id) {
        //글 존재여부 확인
        Users hello = usersRepository.findById(id).orElse(null);
        if (hello == null) {
            return null;
        } else {
            UsersDto dto = new UsersDto();
            UsersDto target = dto.fromEntity(hello);

            //삭제
            usersRepository.deleteById(id);
            return target;
        }
    }
}

