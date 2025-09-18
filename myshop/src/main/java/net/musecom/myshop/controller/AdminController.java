package net.musecom.myshop.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.PopupDto;
import net.musecom.myshop.dto.SiteSettingsDto;
import net.musecom.myshop.service.FileControl;
import net.musecom.myshop.service.PopupService;
import net.musecom.myshop.service.SiteSettingsService;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

	private final SiteSettingsService siteSettingsService;
	private final PopupService popupService;
	private final ServletContext servletContext;	
	private final FileControl fileControl;
	
	@GetMapping({"", "/"})
	public String admin(Model model) {
		model.addAttribute("model", "admin");
		return "admin/index";
		
	}
	
	@GetMapping("/site")
	public String siteForm(Model model) {
			
		SiteSettingsDto sdto = siteSettingsService.getSite();
		
		if (sdto.getSitetitle() == null) sdto.setSitetitle("");
	    if (sdto.getLogo() == null) sdto.setLogo("");
	    if (sdto.getFavicon() == null) sdto.setFavicon("");
	    if (sdto.getSitetitle() == null) sdto.setSitetitle("");
	    if (sdto.getCopyright() == null) sdto.setCopyright("");
	    if (sdto.getWebnumber() == null) sdto.setWebnumber("");
	    if (sdto.getBusinessnumber() == null) sdto.setBusinessnumber("");
	    if (sdto.getComtitle() == null) sdto.setComtitle("");
	    if (sdto.getComname() == null) sdto.setComname("");
	    if (sdto.getComemail() == null) sdto.setComemail("");
	    if (sdto.getComphone() == null) sdto.setComphone("");
	    if (sdto.getComfax() == null) sdto.setComfax("");
	    if (sdto.getAddr() == null) sdto.setAddr("");
	    if (sdto.getAddr2() == null) sdto.setAddr2("");
	    if (sdto.getPersonalname() == null) sdto.setPersonalname("");
	    if (sdto.getPersonalemail() == null) sdto.setPersonalemail("");
	    if (sdto.getTermsUse() == null) sdto.setTermsUse("");
	    if (sdto.getPersonalInfo() == null) sdto.setPersonalInfo("");
		
		model.addAttribute("site", sdto);
		return "admin/site";
		
	}
	
	@PostMapping("/site")
	public String site(
			SiteSettingsDto d, 
			@RequestParam(value="newlogo", required=false) MultipartFile newlogo,
			@RequestParam(value="newfavicon", required=false) MultipartFile newfavicon,
			Model model) throws IOException {
		
		if(newlogo != null && !newlogo.isEmpty()) {
			//1.기존파일 삭제
			  fileControl.deleteFile(d.getLogo());
			//2. 새 파일 업로드
			  String logo = fileControl.saveFile(newlogo, "site");
			//3. set 등록
			  d.setLogo(logo);
		}
		if(newfavicon!=null && !newfavicon.isEmpty()) {
			fileControl.deleteFile(d.getFavicon());
			String favicon = fileControl.saveFile(newfavicon, "site");
			d.setFavicon(favicon);
		}
		
		//eb에 저장 로직
		siteSettingsService.setSite(d);
		
		return "redirect:site";
	}
	
	@GetMapping("/popup")
	public String popup(@RequestParam(name="useable", required=false) Integer useable, Model model) {
		
		List<PopupDto> dtos = null;
		
		if(useable == null) {
			dtos = popupService.findByAll();
		}else {
			if(useable == 1){	
			    dtos = popupService.findByUseable();
		    }else{
			    dtos = popupService.findByAll();
		    }
		}	
		
		model.addAttribute("lists", dtos );
		return "admin/popup";
	}
	
	@PostMapping("/toggle-useable")
	@ResponseBody
	public int toggleUseable(@RequestParam("id") int id){
        try {
			popupService.useableUpdate(id);
			return 1;
		}catch(Exception e) {
			return 0;
		}
	}

	@GetMapping("/popwrite")
	public String popwrite() {
	   return "admin/popwrite";	
	}
	
	@ExceptionHandler(org.springframework.web.multipart.MaxUploadSizeExceededException.class)
	public String overLimit(Model model){
	    model.addAttribute("msg","업로드 용량을 초과했습니다.");
	    return "admin/site";
	}
}
