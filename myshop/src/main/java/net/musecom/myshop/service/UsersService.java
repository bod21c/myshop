package net.musecom.myshop.service;

import java.util.List;

import net.musecom.myshop.dto.AddressDto;
import net.musecom.myshop.dto.UsersDto;

public interface UsersService {
   public long create(UsersDto dto);

   public int createAddress(AddressDto adto);
   public int updateAddress(AddressDto adto);
   public List<AddressDto> addrFindByAll();
   public int deleteAddress(long addressId);
}
