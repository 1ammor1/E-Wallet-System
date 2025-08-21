package main.ewallet907.service;

import main.ewallet907.model.Account;

public interface AccountService {

    boolean createAccount(Account account);
    void signup();
    void login();
    Account getAccount(Account account);
    Account getAccountByUserName(String userName);
    void mainPage(Account account);
    boolean deposit(Account account, double mount);
    boolean withdraw(Account account, double mount);
    boolean changePassword(Account account, String newPassword);
    void removeAccount(Account account);
    boolean transfer(Account account, String userName, double mount);
    void showAccountDetails(Account account);
    void deposit(Account account);
    void withdraw(Account account);
    void changePassword(Account account);
    void transfer(Account account);
}
