package kz.renata.sd_endterm;

import kz.renata.sd_endterm.dto.CustomerDto;
import kz.renata.sd_endterm.service.CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

@SpringBootTest
public class CustomerServiceTest {
    @Autowired
    private CustomerService customerService;

    @Test
    void getAllTest() {
        List<CustomerDto> customerDtoList = customerService.getAll();

        Assertions.assertNotNull(customerDtoList);
        Assertions.assertNotEquals(0, customerDtoList.size());

        for (int i = 0; i < customerDtoList.size(); i++) {
            CustomerDto customerDto = customerDtoList.get(i);

            Assertions.assertNotNull(customerDto.getCustomerId());
            Assertions.assertNotNull(customerDto.getCustomerName());
            Assertions.assertNotNull(customerDto.getCustomerEmail());
            Assertions.assertNotNull(customerDto.getCart());
        }
    }

    @Test
    void addCustomerTest() {
        CustomerDto customerDto = CustomerDto.builder()
                .customerName("John Doe")
                .customerEmail("john.doe@example.com")
                .cart(Arrays.asList(1L))
                .build();

        CustomerDto createdCustomer = customerService.addCustomer(customerDto);

        Assertions.assertNotNull(createdCustomer);
        Assertions.assertNotNull(createdCustomer.getCustomerId());
        Assertions.assertNotNull(createdCustomer.getCustomerName());
        Assertions.assertNotNull(createdCustomer.getCustomerEmail());
        Assertions.assertNotNull(createdCustomer.getCart());

        Assertions.assertEquals(customerDto.getCustomerName(), createdCustomer.getCustomerName());
        Assertions.assertEquals(customerDto.getCustomerEmail(), createdCustomer.getCustomerEmail());
        Assertions.assertEquals(customerDto.getCart().size(), createdCustomer.getCart().size());

        CustomerDto savedCustomer = customerService.getById(createdCustomer.getCustomerId());
        Assertions.assertNotNull(savedCustomer);
        Assertions.assertEquals(createdCustomer.getCart().size(), savedCustomer.getCart().size());
    }

    @Test
    void getByIdTest() {
        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();

        if (!allCustomers.isEmpty()) {
            int randomIndex = random.nextInt(allCustomers.size());
            Long someId = allCustomers.get(randomIndex).getCustomerId();

            CustomerDto customerDto = customerService.getById(someId);

            Assertions.assertNotNull(customerDto);
            Assertions.assertNotNull(customerDto.getCustomerId());
            Assertions.assertNotNull(customerDto.getCustomerName());
            Assertions.assertNotNull(customerDto.getCustomerEmail());
            Assertions.assertNotNull(customerDto.getCart());
        }

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            customerService.getById(-1L);
        });
    }

    @Test
    void updateCustomerTest() {
        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();

        if (!allCustomers.isEmpty()) {
            int randomIndex = random.nextInt(allCustomers.size());
            Long someId = allCustomers.get(randomIndex).getCustomerId();

            CustomerDto customer = CustomerDto.builder()
                    .customerId(someId)
                    .customerName("Updated Name")
                    .customerEmail("updated.email@example.com")
                    .cart(Arrays.asList(1L))
                    .build();

            CustomerDto updated = customerService.updateCustomer(customer.getCustomerId(), customer);

            Assertions.assertNotNull(updated);
            Assertions.assertNotNull(updated.getCustomerId());
            Assertions.assertNotNull(updated.getCustomerName());
            Assertions.assertNotNull(updated.getCustomerEmail());
            Assertions.assertNotNull(updated.getCart());

            CustomerDto changedCustomer = customerService.getById(customer.getCustomerId());

            Assertions.assertNotNull(changedCustomer);
            Assertions.assertEquals(updated.getCustomerId(), changedCustomer.getCustomerId());
            Assertions.assertEquals(updated.getCustomerName(), changedCustomer.getCustomerName());
            Assertions.assertEquals(updated.getCustomerEmail(), changedCustomer.getCustomerEmail());
            Assertions.assertEquals(updated.getCart().size(), changedCustomer.getCart().size());
        }
    }

    @Test
    void deleteCustomerTest() {
        Random random = new Random();
        List<CustomerDto> allCustomers = customerService.getAll();

        if (!allCustomers.isEmpty()) {
            int randomIndex = random.nextInt(allCustomers.size());
            Long someId = allCustomers.get(randomIndex).getCustomerId();

            Assertions.assertTrue(customerService.deleteCustomer(someId));

            Assertions.assertThrows(NoSuchElementException.class, () -> {
                customerService.getById(someId);
            });
        }
    }
}
