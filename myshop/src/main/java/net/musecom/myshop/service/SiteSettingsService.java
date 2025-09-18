package net.musecom.myshop.service;

import net.musecom.myshop.dto.SiteSettingsDto;

public interface SiteSettingsService {
   SiteSettingsDto getSite();
   void setSite(SiteSettingsDto d);
}
