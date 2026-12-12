package com.igris.portfolio.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.igris.portfolio.dto.AccountDTO;
import com.igris.portfolio.entity.Account;
import com.igris.portfolio.repository.AccountRepository;

@Service
@Transactional(readOnly = true)
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<AccountDTO> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public AccountDTO getAccountById(Integer id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found"));

        return convertToDTO(account);
    }

    private AccountDTO convertToDTO(Account account) {
        return new AccountDTO(
                account.getAccountId(),
                account.getUser().getUserId(),
                account.getAccountName(),
                account.getCreationDate(),
                account.getStatus(),
                account.getCurrentBalance(),
                account.getCurrency(),
                account.getDescription()
        );
    }
}
