package com.noobdev.labtask3.service;

import com.noobdev.labtask3.dto.UserRequestDto;
import com.noobdev.labtask3.dto.UserResponseDto;
import com.noobdev.labtask3.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    UserResponseDto create(UserRequestDto user);
    List<User> getAll();
    User findById(Long id);
    Page<User> getAllByPage(Pageable pageable);
    UserResponseDto update(UserRequestDto user,Long userId);
    UserResponseDto delete(Long id);
    List<User> findByContainingKeywordInFirstName(String text);
    Integer findByAgeGreaterThan(int age);
}
