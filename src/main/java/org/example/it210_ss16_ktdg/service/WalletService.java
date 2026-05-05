package org.example.it210_ss16_ktdg.service;

import org.example.it210_ss16_ktdg.model.Wallet;
import org.example.it210_ss16_ktdg.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet from = walletRepository.findById(fromWalletId).orElseThrow();

        from.setBalance(from.getBalance().subtract(amount));
        walletRepository.save(from);

        if (true) {
            throw new RuntimeException("Lỗi xảy ra -> rollback");
        }

        Wallet to = walletRepository.findById(toWalletId).orElseThrow();

        to.setBalance(to.getBalance().add(amount));
        walletRepository.save(to);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}