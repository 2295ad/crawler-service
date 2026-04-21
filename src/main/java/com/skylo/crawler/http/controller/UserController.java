package com.skylo.crawler.http.controller;

import static com.skylo.crawler.dto.constants.ServiceConstants.SUCCESS;

import com.skylo.crawler.dto.CrawlerServiceResponse;
import com.skylo.crawler.dto.UserDTO;
import com.skylo.crawler.dto.UserRequest;
import com.skylo.crawler.service.UserService;
import com.skylo.crawler.utils.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(path = "/user")
@RequiredArgsConstructor
public class UserController {
  private final UserService userService;

  @GetMapping("/v1")
  public CrawlerServiceResponse<UserDTO> fetchUser(@RequestBody @Valid UserRequest request) {
    UserDTO userDTO = userService.fetchUserDetails(request);
    return ResponseUtil.success(SUCCESS, userDTO);
  }
}
