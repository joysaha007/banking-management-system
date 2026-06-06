package com.example.demo.Account;

import com.example.demo.Transaction.Transaction;
import com.example.demo.Transaction.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public String addAccount(Account account) {

        Account lastAccount = accountRepository.findTopAccount();

        String newAccountNumber = "ACC1001";
        if (account.getAccountHolderName().isEmpty()){
            return "Account Holder Name is Empty.";
        }
        if (account.getAccountType().isEmpty()){
            return "Account Type is Empty.";
        }

        if (lastAccount != null) {

            String lastAccNum = lastAccount.getAccountNumber();

            int number = Integer.parseInt(
                    lastAccNum.substring(3)
            );

            newAccountNumber = "ACC" + (number + 1);
        }

        account.setAccountNumber(newAccountNumber);
        account.setAccountStatus("ACTIVE");
        account.setBalance((float)0);
        accountRepository.save(account);

        return "Account Created Successfully. Account Number : "
                + newAccountNumber;
    }

    public List<Account> getAllAccount() {
       return accountRepository.findAll();
    }

    public Account getAccountById(Long id) {
            return accountRepository.findById(id)
                    .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, id + " Not Found"));
    }

    public String deleteAccount(Long id) {
        accountRepository.deleteById(id);
        return id + " Account Delete Successfully.";
    }

    public String updateAccStatus(String accountNumber) {
        Account acc = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, accountNumber + "Account Number Not Found.")
                );
        String st;
        if(acc.getAccountStatus().equals("ACTIVE")){
            acc.setAccountStatus("CLOSED");
            st = acc.getAccountStatus();
            accountRepository.save(acc);
        }else {
            acc.setAccountStatus("ACTIVE");
            st = acc.getAccountStatus();
            accountRepository.save(acc);
        }
        return "Account Status Update Successfully. New Status is : " + st;
    }

    public Account getAccByAccNum(String accountNumber) {
            return accountRepository.findByAccountNumber(accountNumber)
                    .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,  "Account Not Found"));
    }




    public String applyMonthlyInterest() {

        List<Account> accounts =
                accountRepository
                        .findByAccountTypeAndAccountStatus(
                                "SAVINGS",
                                "ACTIVE"
                        );
        Account bank = accountRepository.findByAccountNumber("BANK1001")
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank Account Number Not Exists.")
                );

        float annualInterestRate = 6.0f;
        int count = 0;
        for (Account account : accounts) {
            float balance = account.getBalance();

            float interest = (balance * annualInterestRate) / (100 * 12);

            interest = Math.round(interest * 100.0f) / 100.0f;

            float newBalance = balance + interest;
            bank.setBalance(bank.getBalance()-interest);

            account.setBalance(newBalance);
            accountRepository.save(account);
            accountRepository.save(bank);

            Transaction transaction = new Transaction();

            transaction.setFromAccId("BANK1001");
            transaction.setToAccId(account.getAccountNumber());
            transaction.setAmount(interest);
            transaction.setTranType("MONTHLY_INTEREST");
            transaction.setStatus("SUCCESS");
            transactionRepository.save(transaction);

            count++;
        }

        return
                "Monthly Interest Applied Successfully For "
                        + count +
                        " Accounts";
    }

    public String addBankAcc() {
        if(accountRepository.findByAccountNumber("BANK1001").isEmpty()){
        Account acc = new Account();
        acc.setAccountHolderName("ABC Bank");
        acc.setBalance((float)1000000);
        acc.setAccountStatus("ACTIVE");
        acc.setAccountNumber("BANK1001");
        acc.setAccountType("CURRENT");
        accountRepository.save(acc);
        return "BANK1001 Account Create Successfully.";
        }
            return "BANK1001 Already Exists.";
    }
}
