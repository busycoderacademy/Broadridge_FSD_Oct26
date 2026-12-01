package com.busycoder.loans.services;

import com.busycoder.loans.dto.LoanDto;
import com.busycoder.loans.entities.Loan;
import com.busycoder.loans.exceptions.ResourceNotFoundException;
import com.busycoder.loans.repositories.LoanRepo;
import com.busycoder.loans.util.DtoConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanServiceImpl implements LoanService{
    @Autowired
    private LoanRepo loanRepo;
    @Override
    public LoanDto findByMobile(String mobile) {
        Loan loan=loanRepo.findByMobile(mobile);
        if(loan==null){
            throw new ResourceNotFoundException("loan information is not found");
        }
        return DtoConverter.entityToDto(loan);
    }
}
