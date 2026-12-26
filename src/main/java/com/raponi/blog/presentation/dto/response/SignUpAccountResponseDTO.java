package com.raponi.blog.presentation.dto.response;

import java.time.Instant;

import com.raponi.blog.domain.model.Account;

public class SignUpAccountResponseDTO {

  private String id;
  private String email;
  private String username;
  private Instant createdAt;

  public SignUpAccountResponseDTO(Account account) {
    this.id = account.getId();
    this.email = account.getEmail();
    this.username = account.getUsername();
    this.createdAt = account.getCreatedAt();
  }

  public String getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public String getUsername() {
    return username;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

}
