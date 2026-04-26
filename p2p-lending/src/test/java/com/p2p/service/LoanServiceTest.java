package com.p2p.service;

import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;

public class LoanServiceTest {
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = False)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // ACTION + ASSERT (Act + Assert)
        // =========================
        // Borrower mencoba mengajukan loan
        // Sistem harus MENOLAK dengan melempar exception
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });

    }

    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = TRUE)
        // Ketika borrower mengajukan jumlah pinjaman <= 0
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower lolos proses KYC
        Borrower borrower = new Borrower(true, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman tidak valid
        BigDecimal amount = BigDecimal.valueOf(0);

        // =========================
        // ACTION + ASSERT (Act + Assert)
        // =========================
        // Borrower mencoba mengajukan loan
        // Sistem harus MENOLAK dengan melempar exception
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }

    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = TRUE)
        // Ketika borrower memiliki kredit skor >= threshold
        // Maka sistem harus mengganti status menjadi APPROVED
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower lolos proses KYC
        Borrower borrower = new Borrower(true, 700);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(100000);

        // =========================
        // Act (Action)
        // =========================
        // Borrower mencoba mengajukan loan
        Loan result = loanService.createLoan(borrower, amount);

        // =========================
        // Assert (Expected Result)
        // =========================
        assertEquals(Loan.Status.APPROVED, result.getStatus());
    }

    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        // =====================================================
        // SCENARIO:
        // Borrower terverifikasi (KYC = TRUE)
        // Ketika borrower memiliki kredit skor < threshold
        // Maka sistem harus mengganti status menjadi REJECTED
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower lolos proses KYC
        Borrower borrower = new Borrower(true, 500);

        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();

        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(100000);

        // =========================
        // Act (Action)
        // =========================
        // Borrower mencoba mengajukan loan
        Loan result = loanService.createLoan(borrower, amount);

        // =========================
        // Assert (Expected Result)
        // =========================
        assertEquals(Loan.Status.REJECTED, result.getStatus());
    }
}
