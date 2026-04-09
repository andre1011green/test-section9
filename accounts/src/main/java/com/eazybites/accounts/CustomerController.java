package com.eazybites.accounts;


import com.eazybites.accounts.DTO.CustomerDetailsDto;
import com.eazybites.accounts.service.iCustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag
        (
                name = "REST API for Customers in EazyBank",
                description = "REST APIs in EazyBank to FETCH customer details"
        )
@RequestMapping(path="/api", produces={MediaType.APPLICATION_JSON_VALUE})
@Validated
@RestController
public class CustomerController
{
    private final iCustomerService iCustomerService;

    public CustomerController(iCustomerService iCustomerService)
    {
        this.iCustomerService = iCustomerService;
    }

    @GetMapping("/fetchCustomerDetails")
    public ResponseEntity<CustomerDetailsDto> fetchCustomerDetails(@RequestParam @Pattern(regexp="(^$|[0-9]{10})", message="Mobile number must be 10 digits") String mobileNumber)
    {
        CustomerDetailsDto customerDetailsDto = iCustomerService.fetchCustomerDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.SC_OK).body(customerDetailsDto);
    }
}
