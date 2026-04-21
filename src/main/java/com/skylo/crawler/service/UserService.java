package com.skylo.crawler.service;

import com.skylo.crawler.dto.UserDTO;
import com.skylo.crawler.dto.UserRequest;

public interface UserService {

  UserDTO fetchUserDetails(UserRequest request);
}
