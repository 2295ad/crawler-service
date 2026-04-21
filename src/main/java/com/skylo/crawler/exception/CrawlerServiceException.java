package com.skylo.crawler.exception;

import org.springframework.http.HttpStatus;

public class CrawlerServiceException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  private final HttpStatus httpStatus;

  public CrawlerServiceException(String message, Throwable throwable, HttpStatus httpStatus) {
    super(message, throwable);
    this.httpStatus = httpStatus;
  }

  public CrawlerServiceException(String message, HttpStatus httpStatus, Throwable throwable) {
    super(message, throwable);
    this.httpStatus = httpStatus;
  }

  public CrawlerServiceException(String message, Throwable throwable) {
    super(message, throwable);
    this.httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
  }

  public CrawlerServiceException(String message) {
    super(message);
    this.httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
  }

  public CrawlerServiceException(String message, HttpStatus httpStatus) {
    super(message);
    this.httpStatus = httpStatus;
  }

  public HttpStatus getHttpStatus() {
    return this.httpStatus;
  }
}
