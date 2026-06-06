package com.example.demo.FixedDeposit;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/v2/fixeddeposit")
public class FixedDepositController {
    private final FixedDepositService fixedDepositService;

    public FixedDepositController(FixedDepositService fixedDepositService) {
        this.fixedDepositService = fixedDepositService;
    }

    @PostMapping
    public String addFixeddeposit(@RequestBody FixedDeposit fixedDeposit){
        return fixedDepositService.addFixedDeposit(fixedDeposit);
    }
    @GetMapping
    public List<FixedDeposit> getAlFixedDeposit(){
        return fixedDepositService.getAllFixedDeposit();
    }
    @GetMapping("{fdNumber}")
    public FixedDeposit getFixedDepositByFdId(@PathVariable String fdNumber){
        return fixedDepositService.getFixedDepositById(fdNumber);
    }
    @GetMapping("/active")
    public List<FixedDeposit> activeFD(){
        return fixedDepositService.activeFD();
    }
    @GetMapping("/closed")
    public List<FixedDeposit> closedFD(){
        return fixedDepositService.closedFD();
    }
    @PutMapping("{fdNumber}/{date}")
    public String breakFixedDeposit(@PathVariable String fdNumber,@PathVariable LocalDate date){
        return fixedDepositService.breakFixedDeposit(fdNumber, date);
    }


}

