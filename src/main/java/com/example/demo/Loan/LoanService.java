package com.example.demo.Loan;

import com.example.demo.Account.Account;
import com.example.demo.Account.AccountRepository;
import com.example.demo.FixedDeposit.FixedDeposit;
import com.example.demo.Transaction.Transaction;
import com.example.demo.Transaction.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LoanService {
    private final LoanReposotory loanReposotory;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public LoanService(LoanReposotory loanReposotory, AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.loanReposotory = loanReposotory;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public String applyLoan(Loan loan) {

        Loan lastAccount = loanReposotory.findTopLoanAccount();

        Account acc = accountRepository.findByAccountNumber(loan.getAccountNumber())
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

        if (loanReposotory.existsByAccountNumberAndLoanStatus(acc.getAccountNumber(),"ACTIVE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "USER Already HAVE ONE LOAN"
            );
        }
        String newLoanNumber = "LN1001";
        if (lastAccount != null) {

            String lastAccNum = lastAccount.getLoanNumber();

            int number = Integer.parseInt(
                    lastAccNum.substring(2)
            );

            newLoanNumber = "LN" + (number + 1);
        }

        loan.setLoanStatus("PENDING");
        long days = ChronoUnit.DAYS.between(
                loan.getStartDate(),
                loan.getEndDate()
        );
        long months = ChronoUnit.MONTHS.between(
                loan.getStartDate(),
                loan.getEndDate()
        );

        float totalPayableAmount =
                loan.getAmount() +
                        (loan.getAmount()
                                * loan.getInterestRate()
                                * days) / (100 * 365);
        loan.setLoanNumber(newLoanNumber);
        loan.setTotalPayableAmount(totalPayableAmount);
        loan.setTotalInstallment((int) (months));
        loan.setMonthlyInstallment(loan.getTotalPayableAmount()/(int)(months));
        loanReposotory.save(loan);


        return "Apply Loan Successfully. Loan Number : " + newLoanNumber;
    }


    public String rejectLoan(String loanNumber) {

        Loan ln = loanReposotory.findByLoanNumber(loanNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,"Loan Number Not Found : " + loanNumber)
                );
        if(ln.getLoanStatus().equals("REJECTED")){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Already REJECTED"
            );
        }
        if ( ln.getLoanStatus().equals("ACTIVE")
                || ln.getLoanStatus().equals("CLOSED")
                || ln.getLoanStatus().equals("OVERDUE")
                || ln.getLoanStatus().equals("DEFAULTED")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Cannot Be Rejected"
            );
        }
        ln.setLoanStatus("REJECTED");
        loanReposotory.save(ln);


            return "Loan Rejected Successfully";
    }

    public String approveLoan(String loanNumber) {
        Transaction tran = new Transaction();

        Loan ln = loanReposotory.findByLoanNumber(loanNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,"Loan Number Not Found : " + loanNumber)
                );
        if(ln.getLoanStatus().equals("ACTIVE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Already APPROVED"
            );
        }
        if ( ln.getLoanStatus().equals("REJECTED")
                || ln.getLoanStatus().equals("CLOSED")
                || ln.getLoanStatus().equals("OVERDUE")
                || ln.getLoanStatus().equals("DEFAULTED")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Cannot Be APPROVED"
            );
        }
        Account acc = accountRepository.findByAccountNumber(ln.getAccountNumber())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found " + ln.getAccountNumber())
                );
        Account bank = accountRepository.findByAccountNumber("BANK1001")
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank Account Number Not Exists.")
                );

        ln.setLoanStatus("ACTIVE");
        ln.setRemainingInstallments(ln.getTotalInstallment());
        ln.setNextDueDate(ln.getStartDate().plusMonths(1));
        ln.setPaidInstallments(0);
        ln.setPenaltyAmount((float)(0));
        ln.setRemainingAmount(ln.getTotalPayableAmount());

        acc.setBalance(acc.getBalance()+ ln.getAmount());
        bank.setBalance(bank.getBalance()-ln.getAmount());

        tran.setTranType("LOAN_DISBURSEMENT");
        tran.setToAccId(ln.getAccountNumber());
        tran.setFromAccId("BANK1001");
        tran.setStatus("SUCCESS");
        tran.setAmount(ln.getAmount());


        accountRepository.save(acc);
        accountRepository.save(bank);
        loanReposotory.save(ln);
        transactionRepository.save(tran);



        return "Loan Approve Successfully";
    }

    public String payEMI(String loanNumber, LocalDate date) {

        Transaction tran = new Transaction();

        Loan ln = loanReposotory.findByLoanNumber(loanNumber)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,"Loan Number Not Found : " + loanNumber)
                );
        if(!ln.getLoanStatus().equals("ACTIVE") && !ln.getLoanStatus().equals("OVERDUE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Is Not ACTIVE"
            );}
        Account acc = accountRepository.findByAccountNumber(ln.getAccountNumber())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Account Number Not Found " + ln.getAccountNumber())
                );
        Account bank = accountRepository.findByAccountNumber("BANK1001")
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Bank Account Number Not Exists.")
                );

        float amt = ln.getMonthlyInstallment();

        if (date.isAfter(ln.getNextDueDate())) {
            amt += ln.getMonthlyInstallment() * 0.05f;
        }

        float actualBalance = amt + ln.getPenaltyAmount();
        
        if(acc.getBalance()<actualBalance){
            ln.setLoanStatus("OVERDUE");
            ln.setPenaltyAmount(ln.getMonthlyInstallment() * 0.05f);
            tran.setFromAccId(ln.getAccountNumber());
            tran.setToAccId("BANK1001");
            tran.setAmount(actualBalance);
            tran.setStatus("FAILED");
            tran.setTranType("LOAN_OVERDUE");

            loanReposotory.save(ln);
            transactionRepository.save(tran);
            return "Loan OVERDUE";
        }

        acc.setBalance(acc.getBalance()-actualBalance);
        bank.setBalance(bank.getBalance()+actualBalance);

        tran.setTranType("EMI_PAYMENT");
        tran.setFromAccId(ln.getAccountNumber());
        tran.setToAccId("BANK1001");
        tran.setStatus("SUCCESS");
        tran.setAmount(actualBalance);

        ln.setNextDueDate(ln.getNextDueDate().plusMonths(1));
        ln.setPaidInstallments(ln.getPaidInstallments()+1);
        ln.setRemainingInstallments(ln.getRemainingInstallments()-1);
        ln.setPenaltyAmount((float)0);
        ln.setLoanStatus("ACTIVE");
        ln.setRemainingAmount(ln.getRemainingAmount()-ln.getMonthlyInstallment());

        if (ln.getRemainingInstallments() == 0
                || ln.getRemainingAmount() <= 0) {

            ln.setLoanStatus("CLOSED");

            ln.setRemainingAmount(0f);
        }

        accountRepository.save(acc);
        accountRepository.save(bank);
        loanReposotory.save(ln);
        transactionRepository.save(tran);

        return "EMI Pay Successfully . ";
    }

    public List<Loan> getAllLoans() {
        return loanReposotory.findAll();
    }

    public List<Loan> getLoanByAccNumber(String accountNumber) {
        if (!loanReposotory.existsByAccountNumber(accountNumber)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Loan Account Number Not Exists"
            );
        }
        return loanReposotory.findByAccountNumber(accountNumber);
    }


    public List<Loan> getActiveLoanByAccNumber(String accountNumber) {
        if (!loanReposotory.existsByAccountNumberAndLoanStatus(accountNumber,"ACTIVE")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Active Loan Account Number Not Exists"
            );
        }
        return loanReposotory.findByAccountNumberAndLoanStatus(accountNumber,"ACTIVE");
    }

    public List<Loan> getActiveLoan() {
        return loanReposotory.findByLoanStatus("ACTIVE");
    }

    public List<Loan> getPendingLoan() {
            return loanReposotory.findByLoanStatus("PENDING");
    }
}
