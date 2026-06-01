package com.it211_ss07_01;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public boolean processPayment(String accountNumber,double amount){
        System.out.println("Service: Dang xly thanh toan cho tai khoan "+accountNumber);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}
