package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.CustomerReturn;

public interface CustomerReturnService {

    public CustomerReturn createCustomerReturn(CustomerReturn c);

    public List<CustomerReturn> getAllCustomerReturns();
    
    public CustomerReturn getCustomerReturnById(Long id);
    
}
