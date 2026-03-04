package com.example.demo.service;

import com.example.demo.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    private Long balance = 0L;

    @TrackExecution
    public String deposit(Long amount)
    {
        balance += amount;
        return "Amount of " + amount + " has been added to the balance";
    }

    public String withdraw(Long amount)
    {
        if(balance - amount < 0)
        {
            return "The amount requested exceeds the balance";
        }

        else {
            balance -= amount;
            return "Amount of " + amount + " has been deducted from the balance";
        }
    }
    public Long getBalance()
    {
        return balance;
    }
}
