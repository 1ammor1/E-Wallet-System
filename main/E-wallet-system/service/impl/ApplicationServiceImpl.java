package main.ewallet907.service.impl;

import main.ewallet907.model.Account;
import main.ewallet907.service.AccountService;
import main.ewallet907.service.ApplicationService;
import main.ewallet907.service.ValidationService;

import java.util.Objects;
import java.util.Scanner;

public class ApplicationServiceImpl implements ApplicationService {

    @Override
    public void startApp() {
        AccountService accountService = new AccountServiceImpl();
        System.out.println("---------- hello sir -------------");
        int counter = 0;
        while (true) {
            boolean isExit = false;
            System.out.println("pls enter what you need to do?!");
            System.out.println("1.login              2.signup            3.Exit");
            Scanner scanner = new Scanner(System.in);
            int res = scanner.nextInt();

            switch (res) {
                case 1:
                    accountService.login();
                    break;
                case 2:
                    accountService.signup();
                    break;
                case 3:
                    System.out.println("have a nice day :)");
                    isExit = true;
                    break;
                default:
                    System.out.println("Invalid input :(");
                    counter++;
            }

            if(isExit){
                break;
            }

            if(counter == 4){
                System.out.println("pls try on last time :(");
                break;
            }
        }
    }
}
