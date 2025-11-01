package com.example.partc;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.annotation.Resource;
@Service
public class BankService {
    @Resource private AccountDAO accountDAO;
    @Transactional
    public void transfer(Long fromId, Long toId, double amount){
        Account from = accountDAO.find(fromId);
        Account to = accountDAO.find(toId);
        if(from.getBalance() < amount) throw new RuntimeException("Insufficient funds");
        from.setBalance(from.getBalance() - amount);
        accountDAO.update(from);
        // simulate possible failure
        // int x = 1/0;
        to.setBalance(to.getBalance() + amount);
        accountDAO.update(to);
    }
}
