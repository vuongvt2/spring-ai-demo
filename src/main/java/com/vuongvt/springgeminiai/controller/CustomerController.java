package com.vuongvt.springgeminiai.controller;

import com.vuongvt.springgeminiai.model.customer.CustomerFileDTO;
import com.vuongvt.springgeminiai.model.customer.CustomerInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/customer")
@RestController
public class CustomerController {

    @PostMapping(value = "/{ticketId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String createCustomer(
            @PathVariable Long ticketId,
            @RequestPart("customers") List<CustomerInfo> customers,
            @RequestPart("files") List<MultipartFile> files) {

        int index = 0;
        for (CustomerInfo customer : customers) {
            for (CustomerFileDTO fileDTO : customer.getFiles()) {
                fileDTO.setFile(files.get(index));
                index++;
            }
        }

        return "OK";
    }


    @PostMapping(value = "/v2/{ticketId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String createCustomer2(
            @PathVariable Long ticketId,
            @RequestPart("customers") List<CustomerInfo> customers,
            MultipartHttpServletRequest request) {

        for (CustomerInfo customer : customers) {
            for (CustomerFileDTO fileDTO : customer.getFiles()) {
                MultipartFile realFile = request.getFile(fileDTO.getDocumentType());
                fileDTO.setFile(realFile);
            }
        }

        return "OK";
    }
}
