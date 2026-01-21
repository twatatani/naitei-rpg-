package com.example.naitei.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.naitei.repository.AuthenticationMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginUserDatailsServiceImpl implements UserDetailsService{
	
	private final AuthenticationMapper mapper;
	
	@Autowired
    private AuthenticationMapper authMapper;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return mapper.selectByUserName(username)
				.orElseThrow(() -> new UsernameNotFoundException(username + "は存在しません"));
	}
	
	@Transactional
    public void updateFlag(int userId, boolean flag) {
        authMapper.updateFlag(userId, flag);
    }
	
}
