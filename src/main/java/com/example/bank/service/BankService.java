package com.example.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bank.model.Account;
import com.example.bank.repository.AccountRepository;

@Service
public class BankService {

    @Autowired
    private AccountRepository repo;

    public Account createAccount(Account acc) {
        return repo.save(acc);
    }

    public Account getAccount(int id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public void transferMoney(int from, int to, double amount) {

        Account sender = repo.findById(from).orElseThrow();
        Account receiver = repo.findById(to).orElseThrow();

        // Deduct
        sender.setBalance(sender.getBalance() - amount);
        repo.save(sender);

        // ❌ Force error for rollback testing
        if (amount > 5000) {
            throw new RuntimeException("Transaction Failed!");
        }

        // Add
        receiver.setBalance(receiver.getBalance() + amount);
        repo.save(receiver);
    }
}