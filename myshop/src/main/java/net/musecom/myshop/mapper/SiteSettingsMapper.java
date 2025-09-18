package net.musecom.myshop.mapper;

import org.apache.ibatis.annotations.Mapper;

import net.musecom.myshop.dto.SiteSettingsDto;

@Mapper
public interface SiteSettingsMapper {
   SiteSettingsDto findOne();
   int editSite(SiteSettingsDto d);
}
