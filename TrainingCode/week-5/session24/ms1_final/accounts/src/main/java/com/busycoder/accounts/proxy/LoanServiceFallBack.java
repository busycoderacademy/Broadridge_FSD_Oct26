package com.busycoder.accounts.proxy;

import com.busycoder.accounts.dto.LoanDto;
import org.springframework.stereotype.Service;

@Service
public class LoanServiceFallBack implements LoanServiceProxy{
    @Override
    public LoanDto findByMobileNumber(String mobile) {
        return LoanDto
                .builder()
                .loanId(1111)
                .loanNumber("11111")
                .build();
    }
}
