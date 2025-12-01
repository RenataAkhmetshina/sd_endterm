package kz.renata.sd_endterm.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CategoryDto {
    private Long categoryId;
    private String categoryName;
}
