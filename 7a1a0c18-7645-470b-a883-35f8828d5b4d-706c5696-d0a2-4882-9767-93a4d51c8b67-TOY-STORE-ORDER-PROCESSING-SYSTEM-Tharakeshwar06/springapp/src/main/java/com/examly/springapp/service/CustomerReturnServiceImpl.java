package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService{

    private final CustomerReturnRepo customerReturnRepo;

    public CustomerReturnServiceImpl(CustomerReturnRepo customerReturnRepo) {
        this.customerReturnRepo = customerReturnRepo;
    }

    public CustomerReturn createCustomerReturn(CustomerReturn c){
        return customerReturnRepo.save(c);
    } 
    
    public List<CustomerReturn> getAllCustomerReturns(){
        List<CustomerReturn> customerReturns=customerReturnRepo.findAll();
        if(customerReturns.isEmpty()){
            throw new RuntimeException("No customer Return found");
        }else{
            return customerReturns;
        }
    }

    public CustomerReturn getCustomerReturnById(Long id){
        Optional<CustomerReturn> cust=customerReturnRepo.findById(id);
        if(cust.isPresent()){
            return cust.get();
        }else{
            throw new RuntimeException("No Customer Return found");
        }
    }
    
}
