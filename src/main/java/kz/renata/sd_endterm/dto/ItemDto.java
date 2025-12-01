package kz.renata.sd_endterm.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ItemDto {
    private Long itemId;
    private String itemName;
    private float itemPrice;
    private String categoryName;
}
