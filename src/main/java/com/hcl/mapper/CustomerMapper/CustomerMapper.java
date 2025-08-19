package com.hcl.mapper.CustomerMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.hcl.dto.CustomerDTO;
import com.hcl.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);
    
    @Mapping(source = "name", target = "customerName")
    @Mapping(source = "email", target = "customerEmailAddress")
    @Mapping(source = "phone", target = "customerPhoneNumber")
    @Mapping(source = "product", target = "customerProduct")
    CustomerDTO toDto(Customer customer);
    
    @Mapping(source = "customerName", target = "name")
    @Mapping(source = "customerEmailAddress", target = "email")
    @Mapping(source = "customerPhoneNumber", target = "phone")
    @Mapping(source = "customerProduct", target = "product")
    Customer toEntity(CustomerDTO dto);

}
