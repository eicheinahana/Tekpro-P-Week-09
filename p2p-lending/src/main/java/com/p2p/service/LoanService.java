package com.p2p.service;
import com.p2p.domain.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {
    // Inisialisasi logger
    private static final Logger logger = LogManager.getLogger(LoanService.class);

    public Loan createLoan(Borrower borrower, BigDecimal amount)
    {
        logger.info("Memulai pengajuan loan, amount: {}", amount);
        // =========================
        // VALIDASI UTAMA (TC-01)
        // =========================
        // Jika borrower belum terverifikasi.
        // maka proses harus dihentikan
        validateBorrower(borrower);

        // Jika borrower mengajukan pinjaman <= 0
        // maka proses harus dihentikan
        validateAmount(amount);

        // Membuat objek loan baru
        Loan loan = new Loan();

        // =========================
        // LOGIC SEDERHANA (sementara)
        // =========================
        // Jika credit score tinggi -> APPROVED
        // Jika tidak -> REJECTED
        if (borrower.getCreditScore() >= 600) {
            loan.approve();
            logger.info("Loan APPROVED, credit score: {}", borrower.getCreditScore());
        } else {
            loan.reject();
            logger.warn("Loan REJECTED, credit score: {}", borrower.getCreditScore());
        }
        return loan;
    }

    private void validateBorrower(Borrower borrower) {
        if(!borrower.canApplyLoan()) {
            logger.error("GAGAL: Borrower belum terverifikasi");
            throw new IllegalArgumentException("Borrower not verified");
        }
    }

    private void validateAmount(BigDecimal amount) {
        // dana yang diajukan harus lebih dari 0
        BigDecimal amountThreshold = new BigDecimal(0);
        if (amount.compareTo(amountThreshold) <= 0) {
            logger.error("GAGAL: Amount tidak valid: {}", amount);
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
}
