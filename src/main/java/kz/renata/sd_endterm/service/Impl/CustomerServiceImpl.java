package kz.renata.sd_endterm.service.Impl;

import kz.renata.sd_endterm.dto.CustomerDto;
import kz.renata.sd_endterm.mapper.CustomerMapper;
import kz.renata.sd_endterm.model.Customer;
import kz.renata.sd_endterm.model.Item;
import kz.renata.sd_endterm.repository.CustomerRepository;
import kz.renata.sd_endterm.repository.ItemRepository;
import kz.renata.sd_endterm.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final ItemRepository itemRepository;


    @Override
    public List<CustomerDto> getAll() {
        List<Customer> customerEntityList = customerRepository.findAll();
        return customerMapper.toDtoList(customerEntityList);
    }

    @Override
    public CustomerDto getById(Long customerId) {
        Customer customerEntity = customerRepository.findById(customerId).orElseThrow();
        return customerMapper.toDto(customerEntity);
    }

    public CustomerDto addCustomer(CustomerDto dto) {

        Customer customer = customerMapper.toEntity(dto);

        List<Item> items = itemRepository.findAllById(dto.getCart());
        customer.setCart(items);

        Customer saved = customerRepository.save(customer);
        return customerMapper.toDto(saved);
    }

    public CustomerDto updateCustomer(Long customerId, CustomerDto dto) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow();

        customer.setCustomerName(dto.getCustomerName());
        customer.setCustomerEmail(dto.getCustomerEmail());

        List<Item> items = itemRepository.findAllById(dto.getCart());
        customer.setCart(items);

        Customer saved = customerRepository.save(customer);
        return customerMapper.toDto(saved);
    }


    @Override
    public boolean deleteCustomer(Long customerId) {
        customerRepository.deleteById(customerId);
        return true;
    }
}

