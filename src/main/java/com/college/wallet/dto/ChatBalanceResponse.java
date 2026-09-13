package com.college.wallet.dto;

import java.math.BigDecimal;

public record ChatBalanceResponse(ChatEnum status,String message,BigDecimal balance) {
    
}