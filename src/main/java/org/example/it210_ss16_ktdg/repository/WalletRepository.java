package org.example.it210_ss16_ktdg.repository;

import org.example.it210_ss16_ktdg.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
