package kz.renata.sd_endterm.mapper;

import kz.renata.sd_endterm.dto.CustomerDto;
import kz.renata.sd_endterm.model.Customer;
import kz.renata.sd_endterm.model.Item;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerDto toDto(Customer customer);

    @Mapping(target = "cart", ignore = true)
    Customer toEntity(CustomerDto dto);

    default Long map(Item item) {
        return item != null ? item.getItemId() : null;
    }

    List<CustomerDto> toDtoList(List<Customer> customerEntityList);
}
