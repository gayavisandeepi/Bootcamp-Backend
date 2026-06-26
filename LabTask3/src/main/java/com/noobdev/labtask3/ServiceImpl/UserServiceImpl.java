package com.noobdev.labtask3.ServiceImpl;

import com.noobdev.labtask3.dto.UserRequestDto;
import com.noobdev.labtask3.dto.UserResponseDto;
import com.noobdev.labtask3.model.User;
import com.noobdev.labtask3.repository.UserRepository;
import com.noobdev.labtask3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepository userRepository;

    @Override
    public UserResponseDto create(UserRequestDto userRequestDto) {
        User user = new User();
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName((userRequestDto.getLastName()));
        user.setAge(userRequestDto.getAge());
        String uniqueId = userRequestDto.getFirstName()+userRequestDto.getLastName()+Math.random();
        user.setUniqueId(uniqueId);
        user = userRepository.save(user);
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setUniqueId(user.getUniqueId());
        return  userResponseDto;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        Optional<User> optUser = userRepository.findById(id);
        if(optUser.isEmpty()){
            return null;
        }
        return optUser.get();
    }

    @Override
    public Page<User> getAllByPage(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Override
    public UserResponseDto update(UserRequestDto detailsToBeUpdated,Long userId) {
        Optional<User> existingUser = userRepository.findById(userId);
        if(existingUser.isPresent()){
            User updatedUser = existingUser.get();
            if(!detailsToBeUpdated.getFirstName().isEmpty()){
                updatedUser.setFirstName(detailsToBeUpdated.getFirstName());
            }
            if(detailsToBeUpdated.getLastName().isEmpty()){
                updatedUser.setLastName(detailsToBeUpdated.getLastName());
            }
            if(detailsToBeUpdated.getAge() != null){
                updatedUser.setAge(detailsToBeUpdated.getAge());
            }
            String firstName = detailsToBeUpdated.getFirstName().isEmpty() ? updatedUser.getFirstName() : detailsToBeUpdated.getFirstName();
            String lastName = detailsToBeUpdated.getLastName().isEmpty() ? updatedUser.getLastName() : detailsToBeUpdated.getLastName();
            String uniqueId = firstName+lastName+Math.random();
            updatedUser.setUniqueId(uniqueId);
            updatedUser = userRepository.save(updatedUser);
            UserResponseDto userResponseDto = new UserResponseDto();
            userResponseDto.setUniqueId(updatedUser.getUniqueId());
            return userResponseDto;
        }
        return null;
    }

    @Override
    public UserResponseDto delete(Long id) {
        Optional<User> userToBeDeleted = userRepository.findById(id);
        if(userToBeDeleted.isPresent()){
            userRepository.deleteById(id);
            UserResponseDto deletedUserResponseDto = new UserResponseDto();
            deletedUserResponseDto.setUniqueId(userToBeDeleted.get().getUniqueId());
            return deletedUserResponseDto;
        }
        return null;
    }

    @Override
    public List<User> findByContainingKeywordInFirstName(String text) {
        return userRepository.findAllByFirstNameContaining(text);
    }

    @Override
    public Integer findByAgeGreaterThan(int age) {
        return userRepository.findAllByAgeGreaterThan(age);
    }
}
