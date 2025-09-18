package net.musecom.myshop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.PopupDto;
import net.musecom.myshop.mapper.PopupMapper;

@Service
@RequiredArgsConstructor
public class PopupServiceImpl implements PopupService {

	private final PopupMapper popupMapper;
	
	@Override
	public long create(PopupDto dto) {
		return popupMapper.writePop(dto) ;
	}

	@Override
	public int update(PopupDto adto) {
		// TODO Auto-generated method stub
		return popupMapper.updatePop(adto);
	}

	@Override
	public List<PopupDto> findByAll() {
		// TODO Auto-generated method stub
		return popupMapper.allPop();
	}

	@Override
	public List<PopupDto> findByUseable() {
		// TODO Auto-generated method stub
		return popupMapper.findUseable();
	}

	@Override
	public PopupDto findById(int id) {
		// TODO Auto-generated method stub
		return popupMapper.findById(id);
	}

	@Override
	public int delete(int id) {
		// TODO Auto-generated method stub
		return popupMapper.deletePop(id);
	}

	@Override
	public void useableUpdate(int id) {
		// TODO Auto-generated method stub
		popupMapper.reuseable(id);
	}

}
