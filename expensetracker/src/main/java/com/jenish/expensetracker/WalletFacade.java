package com.jenish.expensetracker;


import org.springframework.stereotype.Component;


@Component
public class WalletFacade {

    private final WalletService walletService;

    public WalletFacade(WalletService walletService) {
        this.walletService = walletService;
    }


    public Wallet createWallet(Wallet wallet) {

        if (walletService.count() > 0) {
            throw new RuntimeException("Wallet already exists");
        }

        return walletService.save(wallet);
    }


    public Wallet getWallet() {
        Wallet wallet = walletService.getWallet();

        if (wallet == null) {
            throw new RuntimeException("Wallet not found");
        }

        return wallet;
    }


    public Wallet addMoney(Float amount) {
        if (amount == null || amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }

        Wallet wallet = getWallet();

        wallet.setBalance(wallet.getBalance() + amount);
        return walletService.addMoney(wallet);
    }

    public Wallet deductMoney(Float amount){
        Wallet wallet = getWallet();
        if (amount == null || amount <= 0) {
            throw new RuntimeException("Amount must be greater than 0");
        }
        if(wallet.getBalance() <= amount)
        {
            throw  new ArithmeticException("You cannot deduct money greater than the balance amount");
        }

        wallet.setBalance(wallet.getBalance() - amount);
        return walletService.deductMoney(wallet);
    }

}