package com.college.wallet.service;

import java.math.BigDecimal;
import java.util.function.Supplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

import com.college.wallet.dto.ChatBalanceResponse;
import com.college.wallet.dto.ChatEnum;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor 
@Service 
public class ChatTools {
    private final PurseService purseService;
    @Bean 
    @Description("Fetch the current student's CampusCredit wallet balance and status.")
    public Supplier getBalance(){
        return ()->{
         BigDecimal b;
         try{
               b=purseService.getBalance();
         }catch(Exception e){
            return new  ChatBalanceResponse(ChatEnum.FAILED,e.getMessage(),BigDecimal.ZERO);
         }
         return  new ChatBalanceResponse(ChatEnum.SUCCESFULL,"The wallet balance amount is ",b);
        };
}
  
}
