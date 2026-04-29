package com.newgen.customerPortal.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.newgen.customerPortal.entity.BankDetails;
import com.newgen.customerPortal.repository.BankDetRepository;

@Service
public class BankDetService {

    private final BankDetRepository bankDetRepo;

    public BankDetService(BankDetRepository bankDetRepo) {
        this.bankDetRepo = bankDetRepo;
    }

    public List<BankDetails> getBankDetails(String customerId) {
        return bankDetRepo.findByCustomerId(customerId);
    }

    @Transactional
    public BankDetails addBankAccount(BankDetails bankDetails) {
        if ("Yes".equalsIgnoreCase(bankDetails.getPrimary())) {
            bankDetRepo.clearPrimaryForCustomer(bankDetails.getCustomerId());
        }
        return bankDetRepo.save(bankDetails);
    }

    @Transactional
    public BankDetails updateBankAccount(String accountId, BankDetails updated) {
        Optional<BankDetails> existing = bankDetRepo.findById(accountId);
        if (!existing.isPresent()) {
            return null;
        }
        BankDetails bank = existing.get();

        if ("Yes".equalsIgnoreCase(updated.getPrimary())) {
            bankDetRepo.clearPrimaryForCustomer(bank.getCustomerId());
        }

        if (updated.getBankName() != null)
            bank.setBankName(updated.getBankName());
        if (updated.getAccountNo() != null)
            bank.setAccountNo(updated.getAccountNo());
        if (updated.getIfsc() != null)
            bank.setIfsc(updated.getIfsc());
        if (updated.getType() != null)
            bank.setType(updated.getType());
        if (updated.getPrimary() != null)
            bank.setPrimary(updated.getPrimary());
        if (updated.getAutoDebit() != null)
            bank.setAutoDebit(updated.getAutoDebit());

        return bankDetRepo.save(bank);
    }

    @Transactional
    public BankDetails setPrimary(String accountId) {
        Optional<BankDetails> existing = bankDetRepo.findById(accountId);
        if (!existing.isPresent()) {
            return null;
        }
        BankDetails bank = existing.get();
        bankDetRepo.clearPrimaryForCustomer(bank.getCustomerId());
        bank.setPrimary("Yes");
        return bankDetRepo.save(bank);
    }
}
