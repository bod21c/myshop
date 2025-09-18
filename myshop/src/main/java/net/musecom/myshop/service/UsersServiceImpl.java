package net.musecom.myshop.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.AddressDto;
import net.musecom.myshop.dto.UsersDto;
import net.musecom.myshop.mapper.AddressMapper;
import net.musecom.myshop.mapper.UsersMapper;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService{
  
	private final UsersMapper usersMapper;
	private final AddressMapper addressMapper;

	@Override
	@Transactional
	public long create(UsersDto dto) {
		usersMapper.insert(dto);
		usersMapper.insertAuthority("ROLE_USER", dto.getUserId());
		return dto.getUserId();
	}

	@Override
	@Transactional
	public int createAddress(AddressDto adto) {
		return addressMapper.addrInsert(adto);
	}

	@Override
	@Transactional
	public int updateAddress(AddressDto adto) {
		return addressMapper.addrUpdate(adto);
	}

	@Override
	public List<AddressDto> addrFindByAll() {
		return addressMapper.addrFindAll();
	}

	@Override
	@Transactional
	public int deleteAddress(long addressId) {
		return addressMapper.addrDelete(addressId);
	}
	
}
