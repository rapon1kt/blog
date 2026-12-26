package com.raponi.blog.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;

import com.raponi.blog.domain.model.Account;
import com.raponi.blog.domain.model.AccountRole;
import com.raponi.blog.infrastructure.persistence.document.AccountDocument;

@Mapper(componentModel = "spring")
public interface AccountInfraMapper {

  default Account toDomain(AccountDocument document) {
    if (document == null) {
      return null;
    }
    return Account.restore(
        document.getId(),
        document.getEmail(),
        document.getUsername(),
        document.getPasswordHash(),
        document.getAvatarUrl(),
        AccountRole.valueOf(document.getRole()),
        document.getCreatedAt(),
        document.getModifiedAt());
  }

  AccountDocument toDocument(Account account);

}
