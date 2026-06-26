package com.noobdev.labtask3.controller;

import com.noobdev.labtask3.ServiceImpl.UserServiceImpl;
import com.noobdev.labtask3.dto.UserRequestDto;
import com.noobdev.labtask3.dto.UserResponseDto;
import com.noobdev.labtask3.model.User;
import com.noobdev.labtask3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    private UserServiceImpl userServiceImpl;

    @PostMapping
    public ResponseEntity<UserResponseDto> create(@RequestBody UserRequestDto userRequestDto){
        return new ResponseEntity<>(userServiceImpl.create(userRequestDto),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll(){
        return  new ResponseEntity<>(userServiceImpl.getAll(),HttpStatus.OK);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<User>> getUsersByPage(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size ){
        Pageable pageable = PageRequest.of(page,size);
        return  new ResponseEntity<>(userServiceImpl.getAllByPage(pageable),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
        return new ResponseEntity<>(userServiceImpl.findById(id),HttpStatus.OK);
    }

    @GetMapping("/firstName/{text}")
    public ResponseEntity<List<User>> findByFirstName(@PathVariable String text){
        return new ResponseEntity<>(userServiceImpl.findByContainingKeywordInFirstName(text),HttpStatus.OK);
    }

    @GetMapping("/ageGreater/{age}")
    public ResponseEntity<Integer> findByAgeGreaterThan(@PathVariable int age){
        return new ResponseEntity<>(userServiceImpl.findByAgeGreaterThan(age),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable  Long id,@RequestBody UserRequestDto updateUserDetails){
        return new ResponseEntity<>(userServiceImpl.update(updateUserDetails,id),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserResponseDto> deleteUser(@PathVariable Long id){
        return new ResponseEntity<>(userServiceImpl.delete(id),HttpStatus.OK);
    }
}
