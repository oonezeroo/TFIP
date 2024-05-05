package ib2023.day24.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import ib2023.day24.repo.AccountRepository;

@Service
public class AccountServices {
    
    @Autowired
    private AccountRepository repository;

    @Autowired
    private PlatformTransactionManager txmanager;

    public void fundsTransfer2(String fromAcct, String toAcct, float amount){

        TransactionTemplate tx = new TransactionTemplate(txmanager);
        TransactionStatus txstatus = txmanager.getTransaction(TransactionDefinition.withDefaults());
        
        try {
            repository.updateBalanceById(fromAcct, -amount);
            repository.updateBalanceById(toAcct, amount);
            txmanager.commit(txstatus); // manually controlling your transaction
        } catch (Exception e) {
            txmanager.rollback(txstatus); 
        }
    }

    // @Transactional(rollbackFor =  AccountsException.class)
    @Transactional
    public void fundTransfer(String fromAcct, String toAcct, float amount) throws AccountsException{
        // start transaction
        // if either of this throws a data access exception(unchecked), it will rollback
        // if throws a checked exception, it will not roll back
        // if (!(repository.updateBalanceById(fromAcct, -amount) && repository.updateBalanceById(toAcct, amount))) {
        //     throw new AccountsException("cannot perform transfer");
        // }

        if (!(repository.updateBalanceById(fromAcct, -amount))) {
            throw new AccountsException("cannot perform transfer");
        }

        if (!repository.updateBalanceById(toAcct, amount)) 
            throw new AccountsException("cannot perform transfer");
        


        
        // commit
    }
}
