package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService service;

    public CustomerReturnController(CustomerReturnService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerReturn> createCustomerReturn(@RequestBody CustomerReturn customerReturn){
        try{
            CustomerReturn custreturn=service.createCustomerReturn(customerReturn);
            return ResponseEntity.status(201).body(custreturn);
        }catch(Exception e){
            return ResponseEntity.status(400).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomerReturns(){
        try{
            List<CustomerReturn> customerReturns=service.getAllCustomerReturns();
            return ResponseEntity.status(200).body(customerReturns);
        }
        catch(Exception e){
            return ResponseEntity.status(204).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getCustomerReturnById(@PathVariable Long id){
        try{
            CustomerReturn cust=service.getCustomerReturnById(id);
            return ResponseEntity.status(200).body(cust);
        }catch(Exception e){
            return ResponseEntity.status(404).build();
        }
    }
    
}
