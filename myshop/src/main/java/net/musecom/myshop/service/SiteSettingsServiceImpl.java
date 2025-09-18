package net.musecom.myshop.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.SiteSettingsDto;
import net.musecom.myshop.mapper.SiteSettingsMapper;

@Service
@RequiredArgsConstructor
public class SiteSettingsServiceImpl implements SiteSettingsService{

	private final SiteSettingsMapper mapper;
	
	@Override
	public SiteSettingsDto getSite() {
		return mapper.findOne();
	}

	@Override
	public void setSite(SiteSettingsDto d) {
		mapper.editSite(d);
	}
   
}
