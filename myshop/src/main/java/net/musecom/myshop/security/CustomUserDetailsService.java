package net.musecom.myshop.security;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.mapper.UsersMapper;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final UsersMapper usersMapper;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        DbUser u = usersMapper.findByUsername(username);
        if(u == null) throw new UsernameNotFoundException("User not found : " + username);
		
        List<String> roles = usersMapper.findRolesByUserId(u.getUserId());
        
		return User.withUsername(u.getUsername())
				   .password(u.getPassword())
				   .disabled(u.getEnabled()==0)
				   .authorities(
                      roles.stream()
                           .map(r -> r.startsWith("ROLE_")? r : "ROLE_" + r)
                           .map(SimpleGrantedAuthority::new)
                           .collect(Collectors.toList())
				    ).build();
	}

	@lombok.Data
	public static class DbUser {
		private long userId;
		private String username;
		private String password;  //암호화된 비번
		private int enabled;  // 1이면 현재회원, 0이면 정지회원
	}
}
