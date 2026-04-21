package com.skylo.crawler.utils;

import com.skylo.crawler.dto.CrawlerServiceResponse;
import com.skylo.crawler.dto.ErrorResponseDTO;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ResponseUtil {
  public <T> CrawlerServiceResponse<T> success(String message, T data) {
    return new CrawlerServiceResponse<>(Boolean.TRUE, message, null, data);
  }

  public <T> CrawlerServiceResponse<T> failure(String message, ErrorResponseDTO error) {
    return new CrawlerServiceResponse<>(Boolean.FALSE, message, error, null);
  }
}
