package com.skylo.crawler.exception.handler;

import com.skylo.crawler.dto.CrawlerServiceResponse;
import com.skylo.crawler.dto.ErrorResponseDTO;
import com.skylo.crawler.exception.CrawlerServiceException;
import com.skylo.crawler.utils.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(CrawlerServiceException.class)
  public ResponseEntity<CrawlerServiceResponse<Object>> handleConsumerServiceException(
      CrawlerServiceException ex, WebRequest request) {
    ErrorResponseDTO error =
        ErrorResponseDTO.builder().code(ex.getHttpStatus()).message(ex.getMessage()).build();
    CrawlerServiceResponse<Object> response = ResponseUtil.failure(ex.getMessage(), error);
    return ResponseEntity.status(ex.getHttpStatus()).body(response);
  }
}
