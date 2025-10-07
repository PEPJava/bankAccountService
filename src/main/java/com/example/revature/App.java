package com.example.revature;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
    ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
    AccountService accountService = context.getBean(AccountService.class);

    accountService.setAccountBalance(1000);
    System.out.println("Initial Balance: " + accountService.getAccountBalance());

    accountService.payBill(200);
    System.out.println("Balance after paying bill of 200: " + accountService.getAccountBalance());

    accountService.applyInterest(5, 1);
    System.out.println("Balance after applying 5% interest for 1 year: " + accountService.getAccountBalance());

    ((AnnotationConfigApplicationContext) context).close();


    }
}
