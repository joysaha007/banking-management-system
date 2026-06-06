package com.example.demo.FixedDeposit;

import com.example.demo.Account.Account;
import com.example.demo.Account.AccountRepository;
import com.example.demo.Transaction.Transaction;
import com.example.demo.Transaction.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class FixedDepositService {
    private final FixedDepositReposotory fixedDepositReposotory;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public FixedDepositService(FixedDepositReposotory fixedDepositReposotory, AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.fixedDepositReposotory = fixedDepositReposotory;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public String addFixedDeposit(FixedDeposit fixedDeposit) {

        Transaction transaction = new Transaction();
        if(fixedDeposit.getAmount()< 50000){
            return "Deposit Amount Started from 500000.";
        }
        FixedDeposit lastAccount = fixedDepositReposotory.findTopFDAccount();

        Account acc = accountRepository.findByAccountNumber(fixedDeposit.getAccountNumber())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found")
                );
        Account bank = accountRepository.findByAccountNumber("BANK1001")
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank Account Number Not Exists.")
                );
        if (!acc.getAccountStatus().equals("ACTIVE")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account Closed"
            );
        }
        String newFDNumber = "FD1001";
        if (lastAccount != null) {

            String lastAccNum = lastAccount.getFdNumber();

            int number = Integer.parseInt(
                    lastAccNum.substring(2)
            );

            newFDNumber = "FD" + (number + 1);
        }



        if (acc.getBalance() < fixedDeposit.getAmount()) {
            transaction.setFromAccId(fixedDeposit.getAccountNumber());
            transaction.setToAccId("BANK1001");
            transaction.setAmount(fixedDeposit.getAmount());
            transaction.setTranType("FixedDeposit");
            transaction.setStatus("FAILED");

            transactionRepository.save(transaction);

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient Balance"
            );
        }
        fixedDeposit.setFdNumber(newFDNumber);
        acc.setBalance(acc.getBalance() - fixedDeposit.getAmount());
        transaction.setFromAccId(fixedDeposit.getAccountNumber());
        transaction.setToAccId("BANK1001");
        bank.setBalance(bank.getBalance() + fixedDeposit.getAmount());
        transaction.setAmount(fixedDeposit.getAmount());
        transaction.setTranType("FixedDeposit");
        transaction.setStatus("SUCCESS");
        fixedDeposit.setStatus("OPEN");

        long days = ChronoUnit.DAYS.between(
                fixedDeposit.getStartDate(),
                fixedDeposit.getMaturityDate()
        );

        float maturityAmount =
                fixedDeposit.getAmount() +
                        (fixedDeposit.getAmount()
                                * fixedDeposit.getInterestRate()
                                * days) / (100 * 365);

        fixedDeposit.setMaturityAmount(maturityAmount);
        accountRepository.save(acc);
        accountRepository.save(bank);
        fixedDepositReposotory.save(fixedDeposit);
        transactionRepository.save(transaction);
        return "Fixed Deposit Create Successfully. FD Number : " + newFDNumber;
    }

    public List<FixedDeposit> getAllFixedDeposit() {
            return fixedDepositReposotory.findAll();
    }

    public FixedDeposit getFixedDepositById(String id) {
        return fixedDepositReposotory.findByFdNumber(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,id + ", FD Number Not Found"));
    }

    public String breakFixedDeposit(String fdNumber, LocalDate date) {
        Transaction transaction = new Transaction();
        FixedDeposit fd = fixedDepositReposotory.findByFdNumber(fdNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,fdNumber +  ", FD Number Not Found")
                );
        if(!fd.getStatus().equals("OPEN")){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "FD Already Closed"
            );
        }
        Account acc = accountRepository.findByAccountNumber(fd.getAccountNumber())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found")
                );
        Account bank = accountRepository.findByAccountNumber("BANK1001")
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank Account Number Not Exists.")
                );
        float payableAmount;
        if(fd.getMaturityDate().equals(date)){
            payableAmount = fd.getMaturityAmount();

        }else {
            long days = ChronoUnit.DAYS.between(
                    fd.getStartDate(),
                    date
            );

            payableAmount =
                    fd.getAmount() +
                            (fd.getAmount()
                                    * (fd.getInterestRate()-5)//deduct 5%
                                    * days) / (100 * 365);



        }

        fd.setPayableAmount(payableAmount);
        acc.setBalance(acc.getBalance()+payableAmount);
        fd.setStatus("CLOSED");
        fd.setBreakDate(date);
        transaction.setStatus("SUCCESS");
        transaction.setTranType("FDBreak");
        transaction.setToAccId(fd.getAccountNumber());
        transaction.setFromAccId("BANK1001");
        transaction.setAmount(payableAmount);
        bank.setBalance(bank.getBalance()-payableAmount);
        accountRepository.save(acc);
        accountRepository.save(bank);
        fixedDepositReposotory.save(fd);
        transactionRepository.save(transaction);
        return "FD Break Successfully";
    }

    public List<FixedDeposit> activeFD() {

        List<FixedDeposit> activeFDs =
                fixedDepositReposotory.findByStatus("OPEN");

        if (activeFDs.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No Active FD Found"
            );
        }

        return activeFDs;
    }

    public List<FixedDeposit> closedFD() {

        List<FixedDeposit> closedFDs =
                fixedDepositReposotory.findByStatus("CLOSED");

        if (closedFDs.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No CLOSED FD Found"
            );
        }

        return closedFDs;
    }
}
