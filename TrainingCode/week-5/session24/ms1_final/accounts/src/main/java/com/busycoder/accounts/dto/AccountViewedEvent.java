package com.busycoder.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountViewedEvent {
    private String mobile;
    private int accountNumber;
    private LocalDateTime viewedTime;

}