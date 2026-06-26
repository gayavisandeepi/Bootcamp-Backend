package com.noobdev.labtask3.repository;

import com.noobdev.labtask3.model.User;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findAllByFirstNameContaining(String text);

    @Query("SELECT COUNT(*) FROM User u WHERE u.age > :age")
    Integer findAllByAgeGreaterThan(int age);
}
