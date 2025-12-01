package kz.renata.sd_endterm;

import jakarta.persistence.SqlResultSetMapping;
import kz.renata.sd_endterm.dto.CustomerDto;
import kz.renata.sd_endterm.mapper.CustomerMapper;
import kz.renata.sd_endterm.model.Category;
import kz.renata.sd_endterm.model.Customer;
import kz.renata.sd_endterm.model.Item;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class CustomerMapperTest {
    @Autowired
    private CustomerMapper customerMapper;

    @Test
    void convertEntityToDtoTest(){
        List<Item> cart = new ArrayList<>();
        Category category = new Category(1L, "Electronics");

        cart.add(new Item(1L, "Laptop", 650000.0f, category, null));

        Customer customerEntity = new Customer(1L, "Renata", "renata@gmail.com", cart);

        CustomerDto customerDto = customerMapper.toDto(customerEntity);

        Assertions.assertNotNull(customerDto);

        Assertions.assertNotNull(customerDto.getCustomerId());
        Assertions.assertNotNull(customerDto.getCustomerName());
        Assertions.assertNotNull(customerDto.getCustomerEmail());
        Assertions.assertNotNull(customerDto.getCart());

        Assertions.assertEquals(customerEntity.getCustomerId(), customerDto.getCustomerId());
        Assertions.assertEquals(customerEntity.getCustomerName(), customerDto.getCustomerName());
        Assertions.assertEquals(customerEntity.getCustomerEmail(), customerDto.getCustomerEmail());
        Assertions.assertEquals(customerEntity.getCart().size(), customerDto.getCart().size());

        List<Long> expectedIds = customerEntity.getCart().stream().map(Item::getItemId).toList();

        Assertions.assertEquals(expectedIds, customerDto.getCart());
    }

    @Test
    void convertDtoToEntityTest(){
        List<Long> cart = List.of(1L,2L,3L);

        CustomerDto customerDto = CustomerDto.builder()
                .customerId(1L)
                .customerName("Renata")
                .customerEmail("renata@gmail.com")
                .cart(cart)
                .build();

        Customer customerEntity = customerMapper.toEntity(customerDto);

        Assertions.assertNotNull(customerEntity);

        Assertions.assertNotNull(customerEntity.getCustomerId());
        Assertions.assertNotNull(customerEntity.getCustomerName());
        Assertions.assertNotNull(customerEntity.getCustomerEmail());

        Assertions.assertEquals(customerDto.getCustomerId(), customerEntity.getCustomerId());
        Assertions.assertEquals(customerDto.getCustomerName(), customerEntity.getCustomerName());
        Assertions.assertEquals(customerDto.getCustomerEmail(), customerEntity.getCustomerEmail());
    }

    @Test
    void convertEntityListToDtoListTest(){
        List<Item> cart = new ArrayList<>();
        Category category = new Category(1L, "Electronics");
        cart.add(new Item(1L, "Laptop", 650000.0f, category, null));
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1L, "Renata", "renata@gmail.com", cart));

        List<CustomerDto> customerDtoList = customerMapper.toDtoList(customers);

        Assertions.assertNotNull(customerDtoList.size());
        Assertions.assertNotEquals(0,customerDtoList.size());

        for(int i = 0; i < customerDtoList.size(); i++){
            CustomerDto customerDto = customerDtoList.get(i);

            Customer customer = customerMapper.toEntity(customerDto);

            Assertions.assertNotNull(customerDto);

            Assertions.assertNotNull(customerDto.getCustomerId());
            Assertions.assertNotNull(customerDto.getCustomerName());
            Assertions.assertNotNull(customerDto.getCustomerEmail());
            Assertions.assertNotNull(customerDto.getCart());

        }
    }

}
