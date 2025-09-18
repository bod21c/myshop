package net.musecom.myshop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import net.musecom.myshop.dto.AddressDto;

@Mapper
public interface AddressMapper {
   
	//주소등록
	int addrInsert(AddressDto dto);
	
	//주소수정
	int addrUpdate(AddressDto dto);
	
	//주소목록
	List<AddressDto> addrFindAll();
	
	//주소삭제
	int addrDelete(@Param("addressId") Long addressId);
}
