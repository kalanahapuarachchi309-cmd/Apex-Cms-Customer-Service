package com.apexcms.customerservice.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponseDTO {

    private Long id;
    private String name;
    private String address;
    private String phone;
    private String email;
}
