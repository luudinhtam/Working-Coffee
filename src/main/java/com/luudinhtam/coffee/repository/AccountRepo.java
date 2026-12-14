package com.luudinhtam.coffee.repository;

import com.luudinhtam.coffee.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository<Account,Long> {

    public Account findByEmail(String email);
}
