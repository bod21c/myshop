package net.musecom.myshop.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.SiteSettingsDto;
import net.musecom.myshop.service.SiteSettingsService;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalSiteAdvice {

	private final SiteSettingsService siteSettingsService;
	
	@ModelAttribute("site")
	public SiteSettingsDto inJectSite() {
		SiteSettingsDto s = siteSettingsService.getSite();
		return s;
	}
	
}
