package com.example.restful.repository;

import com.example.restful.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findById(long id);
    List<Users> findAll();

    void deleteById(long Id);

}
