package com.hms.common.web;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data @NoArgsConstructor @AllArgsConstructor
public class PageResponse<T> {
  private List<T> content;
  private long totalElements;
  private int totalPages;
  private int page;
  private int size;
}
