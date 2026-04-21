package com.skylo.crawler.service.impl;

import com.skylo.crawler.dto.UserDTO;
import com.skylo.crawler.dto.UserRequest;
import com.skylo.crawler.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  @Override
  public UserDTO fetchUserDetails(UserRequest userRequest) {
    log.info("fetch user details ");
    return UserDTO.builder().transaction(userRequest.getTransaction()).lastName("name").build();
  }
}
