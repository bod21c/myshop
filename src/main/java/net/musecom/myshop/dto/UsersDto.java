package net.musecom.myshop.dto;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class UsersDto {
  private Long userId;
  private String username;
  private String password;
  private String email;
  private String phone;
  private String name;
  private Integer enabled;
  private Integer currentPoints;
  private Timestamp lastLoginAt;
  private Integer loginFailCount;
  private Timestamp deletedAt;
  private Timestamp createdAt;
  private Timestamp updatedAt;
  private Integer gradeId;
}
