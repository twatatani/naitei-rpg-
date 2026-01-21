package com.example.naitei.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http
		.csrf(csrf -> csrf.disable())//ここを足した
			.authorizeHttpRequests(authz -> 
			//ログイン画面へのアクセス
			authz.requestMatchers("/title", "/authentication").permitAll()
				 //staticへのアクセスを許可
				 .requestMatchers("/css/**", "/js/**", "/images/**", "/fonts/**").permitAll()
				 .requestMatchers(HttpMethod.POST, "/battle/**").permitAll()//ここを足した
				.anyRequest().authenticated())
			//フォームベースのログイン設定
			.formLogin(form ->
				form.loginPage("/title")
				
				.loginProcessingUrl("/authentication")
				.usernameParameter("usernameInput")
				.passwordParameter("passwordInput")
				.defaultSuccessUrl("/", true)
				.failureUrl("/title?error"))
			.logout(logout ->
				logout.logoutUrl("/logout")
				.logoutSuccessUrl("/title?logout")
				.invalidateHttpSession(true)
				//ログアウト時にcookieを削除する
				.deleteCookies("JSESSIONID"));
		return http.build();
		
		
		
		
	}
}
