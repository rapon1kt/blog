package com.raponi.blog.domain.model;

import java.time.Instant;

public class Account {

  private final String id;
  private String email;
  private String username;
  private String passwordHash;
  private String avatarUrl;
  private AccountRole role;
  private final Instant createdAt;
  private Instant modifiedAt;

  private Account(String id, String email, String username, String passwordHash,
      String avatarUrl, AccountRole role, Instant createdAt, Instant modifiedAt) {
    this.id = id;
    this.email = email;
    this.username = username;
    this.passwordHash = passwordHash;
    this.avatarUrl = avatarUrl;
    this.role = role;
    this.createdAt = createdAt;
    this.modifiedAt = modifiedAt;
  }

  public static Account create(String email, String username, String passwordHash) {
    var now = Instant.now();
    return new Account(null, email, username, passwordHash, null, AccountRole.USER, now, now);
  }

  public static Account restore(String id, String email, String username, String passwordHash,
      String avatarUrl, AccountRole role, Instant createdAt, Instant modifiedAt) {
    return new Account(id, email, username, passwordHash, avatarUrl, role, createdAt, modifiedAt);
  }

  public void changeUsername(String username) {
    this.username = username;
    touch();
  }

  public void changePassword(String passwordHash) {
    this.passwordHash = passwordHash;
    touch();
  }

  public void changeAvatar(String avatarUrl) {
    this.avatarUrl = avatarUrl;
    touch();
  }

  private void touch() {
    this.modifiedAt = Instant.now();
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

  public String getPasswordHash() {
    return passwordHash;
  }

  public String getAvatarUrl() {
    return avatarUrl;
  }

  public AccountRole getRole() {
    return role;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getModifiedAt() {
    return modifiedAt;
  }

}
