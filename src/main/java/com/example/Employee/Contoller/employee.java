package com.example.Employee.Contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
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
    @GetMapping("/calu/add")
    public int add( @RequestParam  int a,@RequestParam  int b){
        int sum =a+b;
        return sum;
    }
    @GetMapping("/val/muti")
     public int muti( @RequestParam  int a,@RequestParam  int b){
        int muti =a*b;
        return muti;
    }

    
}
