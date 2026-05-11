package com.ProjectAadhar.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProjectAadhar.Entity.User;

import java.util.List;   // ✅ CORRECT

@Repository
public interface UserRepository extends JpaRepository<User ,String> {

	

	List<User> findByAge(int age);
}
