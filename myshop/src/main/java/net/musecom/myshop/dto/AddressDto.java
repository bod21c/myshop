package net.musecom.myshop.dto;

import java.sql.Timestamp;

import lombok.Data;

@Data
public class AddressDto {
  private long addressId;
  private String address1;
  private String address2;
  private String zipcode;
  private String recipientName;
  private String recipientPhone;
  private int isDefault;
  private Timestamp createdAt;
  private long userId;
}
