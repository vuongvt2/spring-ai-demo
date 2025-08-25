package com.vuongvt.springgeminiai.model.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerInfo {
    private String customerName;
    private String customerType;
    private List<CustomerFileDTO> files;
}
