package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Long>{
	public List<UserEntity> findByName(String name);
	Optional<UserEntity> findByUsername(String username);
	
}
