package com.busycoder.accounts.proxy;

import com.busycoder.accounts.config.FeignConfig;
import com.busycoder.accounts.dto.LoanDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

//@FeignClient(name = "loan-service", url = "http://localhost:8090")
@FeignClient(name = "loans", configuration = FeignConfig.class,
        fallback = LoanServiceFallBack.class)
public interface LoanServiceProxy {
    @GetMapping(path = "api/fetch")
    public LoanDto findByMobileNumber(@RequestParam(name="mobile") String mobile);
}
