package kz.renata.sd_endterm.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class CustomerDto {
    private Long customerId;
    private String customerName;
    private String customerEmail;
    private List<Long> cart;
}
