package com.skylo.crawler.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CrawlerServiceResponse<T> {
  private Boolean success;
  private String message;
  private ErrorResponseDTO error;
  private T data;
}
