package com.eazybites.accounts.service;

import com.eazybites.accounts.DTO.CustomerDTO;
import com.eazybites.accounts.entity.Accounts;
import org.springframework.stereotype.Service;


public interface IAccountsService
{
    /**
     *
     *@param customerDTO - CustomerDTO Object
     */
    public void createAccount(CustomerDTO customerDTO);

    /**
     *
     *@param mobileNumber - Input Mobile Number
     *@return Accounts Details based on a given mobileNumber
     */
    CustomerDTO fetchAccount(String mobileNumber);

    /**
     *
     *@param customerDTO - CustomerDTO Object
     *@return Boolean indicating if the update of Account details is successful or not
     */
    Boolean updateAccount(CustomerDTO customerDTO);

    /**
     *
     *@param mobileNumber - Input Mobile Number
     *@return Boolean indicating if the delete of the Account details is successful or not
     */
    Boolean deleteAccount(String mobileNumber);
}

