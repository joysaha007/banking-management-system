package com.example.demo.Loan;

import com.example.demo.Account.AccountService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/v2/loan")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
    @PostMapping
    public String applyLoan(@RequestBody Loan loan){
        return loanService.applyLoan(loan);
    }
    @PutMapping("/reject/{loanNumber}")
    public String rejectLoan(@PathVariable String loanNumber){
        return loanService.rejectLoan(loanNumber);
    }
    @PutMapping("/approve/{loanNumber}")
    public String approveLoan(@PathVariable String loanNumber){
        return loanService.approveLoan(loanNumber);
    }
    @PutMapping("/emi/{loanNumber}/{date}")
    public String payEMI(@PathVariable String loanNumber, @PathVariable LocalDate date){
        return loanService.payEMI(loanNumber,date);
    }
    @GetMapping
    public List<Loan> getAllLoan(){
        return loanService.getAllLoans();
    }
    @GetMapping("/accountnumber/{accountNumber}")
    public List<Loan> getLoanByAccNumber(@PathVariable String accountNumber){
        return loanService.getLoanByAccNumber(accountNumber);
    }
    @GetMapping("/status/accountnumber/{accountNumber}")
    public List<Loan> getActiveLoanByAccNumber(@PathVariable String accountNumber){
        return loanService.getActiveLoanByAccNumber(accountNumber);
    }
    @GetMapping("/status/active")
    public List<Loan> getActiveLoan(){
        return loanService.getActiveLoan();
    }
    @GetMapping("/status/pending")
    public List<Loan> getPendingLoan(){
        return loanService.getPendingLoan();
    }



}
