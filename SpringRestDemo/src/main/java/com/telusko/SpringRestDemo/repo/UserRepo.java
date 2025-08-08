package com.telusko.SpringRestDemo.repo;


import com.telusko.SpringRestDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {

    User findByUsername(String Username);
}
