package com.api.servico02.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final Map<String, String> users = new HashMap<>();
	private final PasswordEncoder passwordEncoder;

	public CustomUserDetailsService(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
		users.put("admin", this.passwordEncoder.encode("admin123"));
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		String encodedPassword = users.get(username);
		if (encodedPassword == null) {
			throw new UsernameNotFoundException("Usuário não encontrado: " + username);
		}
		return new User(username, encodedPassword, Collections.singleton(new SimpleGrantedAuthority("ROLE_USER")));
	}
}
