package org.example.micoachat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AchatResDto {
    private Long id;
    private LocalDate date;
    private List<ProductDto> products;
    private String currency;
    private Double total;
}