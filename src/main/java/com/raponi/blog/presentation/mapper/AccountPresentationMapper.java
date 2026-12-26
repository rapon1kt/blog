package com.raponi.blog.presentation.mapper;

import org.mapstruct.Mapper;

import com.raponi.blog.application.command.SignInAccountCommand;
import com.raponi.blog.application.command.SignUpAccountCommand;
import com.raponi.blog.presentation.dto.request.SignInAccountRequestDTO;
import com.raponi.blog.presentation.dto.request.SignUpAccountRequestDTO;

@Mapper(componentModel = "spring")
public interface AccountPresentationMapper {

  SignUpAccountCommand toSignUpCommand(SignUpAccountRequestDTO requestDTO);

  SignInAccountCommand toSignInCommand(SignInAccountRequestDTO requestDTO);

}
