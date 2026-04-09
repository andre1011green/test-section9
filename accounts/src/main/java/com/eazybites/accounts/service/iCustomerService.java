package com.eazybites.accounts.service;

import com.eazybites.accounts.DTO.CustomerDetailsDto;

public interface iCustomerService
{
    /**
     *
     *@param mobileNumber - Input Mobile Number
     *@return Customer Details based on a given mobileNumber
     */
    CustomerDetailsDto fetchCustomerDetails(String mobileNumber);
}
