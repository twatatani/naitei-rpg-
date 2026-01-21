package com.example.naitei.repository;

import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.naitei.entity.Authentication;

@Mapper
public interface AuthenticationMapper {
	Optional<Authentication> selectByUserName(String username);
	
	void updateFlag(@Param("userId") int userId, @Param("flag") boolean flag);
}
