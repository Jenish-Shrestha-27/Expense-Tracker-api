package com.jenish.expensetracker;

import org.springframework.stereotype.Service;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Wallet save(Wallet wallet) {
        return walletRepository.save(wallet);
    }

    public Wallet getWallet() {
        return walletRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    public long count() {
        return walletRepository.count();
    }


    public Wallet addMoney(Wallet wallet) {
        return walletRepository.save(wallet);
    }


    public Wallet deductMoney( Wallet wallet) {

        return walletRepository.save(wallet);
    }
}