package net.musecom.myshop.dto;

import java.sql.Timestamp;

import lombok.Data;
@Data
public class PopupDto {
   private int id;
   private String title;
   private String content;
   private int pwidth;
   private int pheight;
   private String ptop;
   private String pleft;
   private int useable;
   private Timestamp createAt;
}
