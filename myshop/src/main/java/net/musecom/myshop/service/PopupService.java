package net.musecom.myshop.service;

import java.util.List;

import net.musecom.myshop.dto.PopupDto;

public interface PopupService {
	   public long create(PopupDto dto);
	   public int update(PopupDto adto);
	   public List<PopupDto> findByAll();
	   public List<PopupDto> findByUseable();
	   public PopupDto findById(int id);
	   public int delete(int id);
	   public void useableUpdate(int id);
}
