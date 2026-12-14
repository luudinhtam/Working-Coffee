package com.luudinhtam.coffee.service;

import com.luudinhtam.coffee.entity.Account;
import com.luudinhtam.coffee.repository.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepo accountRepo;

    public Account authenticate(String email, String password) {

        Account account = accountRepo.findByEmail(email);

        // Account doesn't exist
        if (account == null) {
            // TODO: return a special DTO means an email doesn't exist, throw exception represent email doesn't exist.
            return null;
        }

        // Wrong password
        if (!account.getPassword().equals(password)) { // TODO: Decode password
            return null; // TODO: return a special DTO means wrong password, throw exception.
        }

        // TODO: if account.getActive()

        // Block use role 3: Member
        if (account.getRole() == 3) {
            return null; // TODO: return DTO or exception
        }

        return account; // Account with role 1 or 2

    }

    // Used for code first, data initializer
    public void save(Account account) {
        accountRepo.save(account);
    }

}
