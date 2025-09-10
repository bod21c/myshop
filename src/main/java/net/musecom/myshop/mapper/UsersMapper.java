package net.musecom.myshop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import net.musecom.myshop.dto.UsersDto;
import net.musecom.myshop.security.CustomUserDetailsService.DbUser;

@Mapper
public interface UsersMapper {

   //아이디 검색
   DbUser findByUsername(@Param("username") String username);
   
   //권한검색
   List<String> findRolesByUserId(@Param("userId") long userId);
	
   //로그인 및 유저아이디 이용한 검색	
   UsersDto findById(@Param("userId") Long userId);

   //회원 전체 명단 검색
   List<UsersDto> findAll(@Param("offset") int offset, @Param("limit") int limit);
   
   //회원 수
   int countAll();
   
   //회원가입
   int insert(UsersDto dto);
   
   void insertAuthority(@Param("role") String role, @Param("userId") long userId);
   
   //회원수정
   int update(UsersDto dto);
   
   //회원삭제
   int delete(@Param("userId") Long userId);
}
