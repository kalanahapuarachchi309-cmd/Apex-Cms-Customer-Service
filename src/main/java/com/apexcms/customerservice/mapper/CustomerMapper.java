package com.apexcms.customerservice.mapper;

import com.apexcms.customerservice.dto.CustomerRequestDTO;
import com.apexcms.customerservice.dto.CustomerResponseDTO;
import com.apexcms.customerservice.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerResponseDTO toResponseDto(Customer customer);

    Customer toEntity(CustomerRequestDTO dto);

}
