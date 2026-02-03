package com.app.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {

    private Integer id;
    private String title;
    private String author;
    private Double price;
}
