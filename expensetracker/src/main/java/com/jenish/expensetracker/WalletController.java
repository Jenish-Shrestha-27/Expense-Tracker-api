package com.jenish.expensetracker;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/wallet")
public class WalletController {

    private final WalletFacade walletFacade;

    public WalletController(WalletFacade walletFacade) {
        this.walletFacade = walletFacade;
    }

    @GetMapping
    public ResponseEntity<Wallet> getWallet() {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(walletFacade.getWallet());
    }

    @PostMapping
    public ResponseEntity<Wallet> createWallet(@RequestBody Wallet wallet) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(walletFacade.createWallet(wallet));
    }

    @PutMapping("/{id}/deduct")
    public ResponseEntity<Wallet> deductWallet(@PathVariable Long id,
                                               @RequestBody Wallet wallet) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(walletFacade.deductMoney(wallet.getBalance()));
    }


    @PutMapping("/{id}/add")
    public ResponseEntity<Wallet> addMoney(@RequestBody Wallet wallet) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(walletFacade.addMoney(wallet.getBalance()));
    }
}