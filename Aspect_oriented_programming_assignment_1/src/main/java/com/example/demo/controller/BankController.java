package com.example.demo.controller;

import com.example.demo.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {
    @Autowired
    BankService bankService;

    @GetMapping("/balance")
    public Long getBalance()
    {
        return bankService.getBalance();
    }

    @PostMapping("/withdraw/{amount}")
    public String withdraw(@PathVariable Long amount)
    {
        return bankService.withdraw(amount);
    }

    @PostMapping("/deposit/{amount}")
    public String deposit( @PathVariable Long amount)
    {
        return bankService.deposit(amount);
    }
}
