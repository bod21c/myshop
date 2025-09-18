package net.musecom.myshop.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import javax.servlet.ServletContext;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FileControl {
   private final ServletContext servletContext;	
   private final String uploadUrlPrefix = "/resources/upload";

   public String saveFile(MultipartFile file, String subdir) throws IOException {
	   String today = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
	   //String rootPath = servletContext.getRealPath(uploadUrlPrefix)+"/upload/"+subdir+"/"+today;
	   
	   String rootPath = servletContext.getRealPath(uploadUrlPrefix) + File.separator + subdir + File.separator + today;
	   
	   File dir = new File(rootPath);
	   if(!dir.exists()) dir.mkdirs();  //202511같은 파일의 경로가 없을 경우 만듬
	   
	   String ext = "";
	   String orig = file.getOriginalFilename();
	   if(StringUtils.hasText(orig) && orig.lastIndexOf('.') != -1) {
		   ext = orig.substring(orig.lastIndexOf('.'));
	   }
	   String newName = UUID.randomUUID() + ext;
	   File dest = new File(dir, newName); 
	   file.transferTo(dest);
	   return  "/"+ subdir + "/" + today + "/" + newName;
    }
   
   public boolean deleteFile(String webPath) {
	   String realDir = servletContext.getRealPath(uploadUrlPrefix) + webPath;
	   if(!StringUtils.hasText(realDir)) return false;
	   File f = new File(realDir);
	   
	   return f.exists() && f.isFile() && f.delete();
   }

}
