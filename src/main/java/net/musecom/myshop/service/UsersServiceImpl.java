package net.musecom.myshop.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.UsersDto;
import net.musecom.myshop.mapper.UsersMapper;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService{
  
	private final UsersMapper usersMapper;

	@Override
	@Transactional
	public void create(UsersDto dto) {
		usersMapper.insert(dto);
		usersMapper.insertAuthority("ROLE_USER", dto.getUserId());	
	}
	
}
