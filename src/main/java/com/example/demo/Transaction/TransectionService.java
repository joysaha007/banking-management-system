package com.example.demo.Transaction;


import com.example.demo.Account.Account;
import com.example.demo.Account.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class TransectionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransectionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    public List<Transaction> getAllTransaction() {
            return transactionRepository.findAll();
    }

    public List<Transaction> getTranByAcc(String accountNumber) {

        Account acc = accountRepository.findByAccountNumber(accountNumber)
        .orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, accountNumber + "Account Number Not Found")
        );
        return transactionRepository.findByFromAccIdOrToAccId(acc.getAccountNumber(),acc.getAccountNumber());
    }

    public String addDeposit(Transaction transaction) {
        Account acc = accountRepository.findByAccountNumber(transaction.getToAccId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found")
                );

        if (!acc.getAccountStatus().equals("ACTIVE")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account Closed"
            );
        }
            acc.setBalance(acc.getBalance() + transaction.getAmount());
            transaction.setTranType("DEPOSIT");
            transaction.setStatus("SUCCESS");
            accountRepository.save(acc);
            transactionRepository.save(transaction);

        return "Account Deposit Successfully. New Account Balance : " + acc.getBalance();


    }

    public String addWithdraw(Transaction transaction) {
        Account acc = accountRepository.findByAccountNumber(transaction.getFromAccId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found")
                );

        if (!acc.getAccountStatus().equals("ACTIVE")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account Closed"
            );
        }
            if (acc.getBalance() < transaction.getAmount()) {

                transaction.setTranType("WITHDRAW");
                transaction.setStatus("FAILED");
                transactionRepository.save(transaction);

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Insufficient Balance"
                );
        }
            acc.setBalance(acc.getBalance() - transaction.getAmount());
            transaction.setTranType("WITHDRAW");
            transaction.setStatus("SUCCESS");
            accountRepository.save(acc);
            transactionRepository.save(transaction);
            return "Account Withdraw Successfully. New Account Balance : " + acc.getBalance();

    }

    public String addTransfer(Transaction transaction) {
        if (transaction.getFromAccId().equals(transaction.getToAccId())){
            return "Both Account are Same.";
        }
        Account fromAcc = accountRepository.findByAccountNumber(transaction.getFromAccId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "From Account Number Not Found")
                );
        Account toAcc = accountRepository.findByAccountNumber(transaction.getToAccId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "To Account Number Not Found")
                );
        if (!fromAcc.getAccountStatus().equals("ACTIVE") || !toAcc.getAccountStatus().equals("ACTIVE")  ){

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Account Closed"
                );
            }
            if (fromAcc.getBalance() < transaction.getAmount()) {

                transaction.setTranType("TRANSFER");
                transaction.setStatus("FAILED");

                transactionRepository.save(transaction);

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Insufficient Balance"
                );

            }
            fromAcc.setBalance(fromAcc.getBalance() - transaction.getAmount());
            toAcc.setBalance(toAcc.getBalance()+transaction.getAmount());
            transaction.setTranType("TRANSFER");
            transaction.setStatus("SUCCESS");
            accountRepository.save(fromAcc);
            accountRepository.save(toAcc);
            transactionRepository.save(transaction);
            return "Account Transfer " + transaction.getFromAccId() +
                    " to " + transaction.getToAccId() + " Amount : " + transaction.getAmount() + " Successfully.";

}
}
