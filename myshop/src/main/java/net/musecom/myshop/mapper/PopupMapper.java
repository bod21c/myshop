package net.musecom.myshop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import net.musecom.myshop.dto.PopupDto;
import net.musecom.myshop.dto.PopupFileDto;

@Mapper
public interface PopupMapper {
  List<PopupDto> allPop();
  List<PopupDto> findUseable();
  PopupDto findById(int id);
 
  int updatePop(PopupDto d);
  int deletePop(int id);
  int writePop(PopupDto d);
  int reuseable(int id);
  
  //파일설정
  int insertFile(PopupFileDto f);
  List<PopupFileDto> findFilesByPopupId(int popupId);
  int deleteFilesByPopupId(int popupId); //popupId를 이용해 관련 파일 모두 삭제
  int deleteFileByFilename(String filename); //파일이름을 이용해 해당 파일만 삭제


}
