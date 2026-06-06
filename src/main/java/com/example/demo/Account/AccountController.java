package com.example.demo.Account;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v2/account")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {

        this.accountService = accountService;
    }

    @PostMapping
    public String addAccount(@RequestBody Account account){

        return accountService.addAccount(account);
    }
    @GetMapping
    public List<Account> getAccounts(){
        return accountService.getAllAccount();
    }
    @GetMapping("id/{id}")
    public Account getAccountById(@PathVariable Long id){
        return accountService.getAccountById(id);
    }
    @GetMapping("{accountNumber}")
    public Account getAccountByAccNum(@PathVariable String accountNumber){
        return  accountService.getAccByAccNum(accountNumber);
    }
    @DeleteMapping("{id}")
    public String deleteAccount(@PathVariable Long id){
        return accountService.deleteAccount(id);
    }
    @PutMapping("/status/{accountNumber}")
    public String updateStatus(@PathVariable String accountNumber){
         return accountService.updateAccStatus(accountNumber);
    }
    @PostMapping("/interest")
    public String applyInterest(){
        return  accountService.applyMonthlyInterest();
    }
    @PostMapping("/bank")
    public String addBankAcc(){
        return accountService.addBankAcc();
    }
}
