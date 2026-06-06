package com.example.demo.Transaction;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/v2/tran")
public class TransactionController {
    private final TransectionService transectionService;

    public TransactionController(TransectionService transectionService) {
        this.transectionService = transectionService;
    }

    @GetMapping
    public List<Transaction> getTransections(){
        return transectionService.getAllTransaction();
    }
    @GetMapping("{accountNumber}")
    public List<Transaction> getTranByAcc(@PathVariable String accountNumber){
        return transectionService.getTranByAcc(accountNumber);
    }
    @PostMapping("deposit")
    public String deposit(@RequestBody Transaction transaction){
         return transectionService.addDeposit(transaction);
    }
    @PostMapping("withdraw")
    public String withdraw(@RequestBody Transaction transaction){
        return transectionService.addWithdraw(transaction);
    }
    @PostMapping("transfer")
    public String transfer(@RequestBody Transaction transaction){
        return transectionService.addTransfer(transaction);
    }
}
