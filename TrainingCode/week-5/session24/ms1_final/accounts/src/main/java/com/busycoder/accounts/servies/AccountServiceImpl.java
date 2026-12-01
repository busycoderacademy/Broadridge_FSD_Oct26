package com.busycoder.accounts.servies;

import com.busycoder.accounts.dto.*;
import com.busycoder.accounts.entities.Account;
import com.busycoder.accounts.exceptions.ResourceNotFoundException;
import com.busycoder.accounts.proxy.CardServiceProxy;
import com.busycoder.accounts.proxy.LoanServiceProxy;
import com.busycoder.accounts.repo.AccountRepo;
import com.busycoder.accounts.util.DtoConvertor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService{

    private final AccountRepo accountRepo;
    private final CardServiceProxy cardServiceProxy;
    private final LoanServiceProxy loanServiceProxy;
    private final  AccountViewProducer accountViewProducer;

    @Override
    public List<AccountDto> getAll() {
        return accountRepo.findAll().stream()
                .map(DtoConvertor::entityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto getByMobile(String mobile) {
        Account account=accountRepo.findByMobile(mobile);
        if(account==null){
            throw new ResourceNotFoundException("account with this mobile no "+ mobile+" is not found");
        }
        return DtoConvertor.entityToDto(account);
    }

    @Override
    public AccountInfoDto getAccountDetails(String mobile) {

        //somehow we should able to call the
        // loans and cards ms and get the related inforation
        //http://localhost:8090/loans?mobile=7088993300
//        LoanDto loanDto = restTemplate.getForObject("http://localhost:8090/api/fetch?mobile=" + mobile, LoanDto.class);
//        CardDto cardDto = restTemplate.getForObject("http://localhost:9090/api/fetch?mobile=" + mobile, CardDto.class);

       // http://localhost:9090/cards?mobile=7088993300

        LoanDto loanDto=loanServiceProxy.findByMobileNumber(mobile);
        CardDto cardDto=cardServiceProxy.findByMobileNumber(mobile);

        AccountInfoDto accountInfoDto=new AccountInfoDto();
        accountInfoDto.setAccountDto(getByMobile(mobile));
        accountInfoDto.setLoanDto(loanDto);
        accountInfoDto.setCardDto(cardDto);

        AccountViewedEvent accountViewedEvent=AccountViewedEvent
                .builder()
                .accountNumber(getByMobile(mobile).getAccId())
                .viewedTime(LocalDateTime.now())
                .mobile(mobile)
                .build();

        accountViewProducer.publish(accountViewedEvent);
        return accountInfoDto;
    }

    @Override
    public String addAccount(AccountDto accountDto) {
        Account account=DtoConvertor.dtoToEntity(accountDto);
        accountRepo.save(account);
        accountDto.setAccId(account.getAccId());
        return "account is added successfully";
    }
}
