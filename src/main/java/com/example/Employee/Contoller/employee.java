package com.example.Employee.Contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class employee {
    @GetMapping("/id/{id}")
    public String  id(@PathVariable String id){
        return " employee_id"+ id;
        
    }
    @GetMapping ("/dep/{dep}")
    public  String dep(@PathVariable  String dep){
        return "employee_dep"+dep;
    }

    
}
