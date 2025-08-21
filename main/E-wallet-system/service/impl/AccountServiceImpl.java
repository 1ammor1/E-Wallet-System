package main.ewallet907.service.impl;

import main.ewallet907.model.Account;
import main.ewallet907.model.EWallet;
import main.ewallet907.service.AccountService;
import main.ewallet907.service.ValidationService;

import java.util.Objects;
import java.util.Scanner;

public class AccountServiceImpl implements AccountService {

    private ValidationService validationService = new ValidationServiceImpl();
    private EWallet eWallet = new EWallet();

    @Override
    public boolean createAccount(Account account) {
        boolean exists = eWallet.getAccounts()
                .stream()
                .anyMatch(acc -> acc.getUserName().equals(account.getUserName()));

        if (exists) {
            return false;
        }
        eWallet.getAccounts().add(account);
        return true;
    }

    @Override
    public void signup() {
        Scanner scanner = new Scanner(System.in);
        boolean res = false;
        String userName;
        do {
            System.out.println("pls enter userName");
            userName = scanner.nextLine();
            res = !validationService.isUserNameValid(userName);
            if (res) {
                System.out.println("invalid user name");
            }
        } while (res);

        String password;
        do {
            System.out.println("pls enter password");
            password = scanner.nextLine();
            if (!validationService.isPasswordValid(password)) {
                System.out.println("invalid password");
                return;
            }
        } while (res);

        String phoneNumber;
        do {
            System.out.println("pls enter phoneNumber");
            phoneNumber = scanner.nextLine();
            if (!validationService.isPhoneNumberValid(phoneNumber)) {
                System.out.println("invalid phone number");
                return;
            }
        } while (res);

        Integer age;
        do {
            System.out.println("pls enter age");
            age = scanner.nextInt();
            if (!validationService.isAgeValid(age)) {
                System.out.println("Age must be greater than or equal to 19");
                return;
            }
        } while (res);

        Account account = new Account(userName, password, phoneNumber, age);

        boolean isAccountCreated = createAccount(account);
        if (isAccountCreated) {
            System.out.println("account created success :)");
        } else {
            System.out.println("there exist account with same user name :(");
        }
    }

    @Override
    public void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("pls enter userName");
        String userName = scanner.nextLine();
        System.out.println("pls enter password");
        String password = scanner.nextLine();

        Account account = new Account(userName, password);
        account = getAccount(account);

        if (Objects.nonNull(account)) {
            System.out.println("Login success :)");
            mainPage(account);
        } else {
            System.out.println("invalid username or password :)");
        }
    }

    @Override
    public Account getAccount(Account account) {
        return eWallet.getAccounts()
                .stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()) &&
                        acc.getPassword().equals(account.getPassword()))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Account getAccountByUserName(String userName) {
        return eWallet.getAccounts()
                .stream()
                .filter(account -> account.getUserName().equals(userName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void mainPage(Account account) {
        while (true) {
            boolean isExit = false;
            Scanner scanner = new Scanner(System.in);
            System.out.println("1.deposit  2.withdraw  3.transfer  4.show account details  5.change password  6.remove account  7.logout");
            int res = scanner.nextInt();
            switch (res) {
                case 1:
                    deposit(account);
                    break;
                case 2:
                    withdraw(account);
                    break;
                case 3:
                    transfer(account);
                    break;
                case 4:
                    showAccountDetails(account);
                    break;
                case 5:
                    changePassword(account);
                    break;
                case 6:
                    removeAccount(account);
                    break;
                case 7:
                    isExit = true;
                    System.out.println("have a nice day :)");
                    break;
                default:
            }

            if (isExit) {
                break;
            }
        }
    }

    @Override
    public boolean deposit(Account account, double mount) {
        Account acc = getAccount(account);
        if (Objects.nonNull(acc)) {
            acc.setBalance(acc.getBalance() + mount);
            return true;
        }
        return false;
    }

    @Override
    public boolean withdraw(Account account, double amount) {
        Account acc = getAccount(account);
        if (Objects.nonNull(acc)) {
            if (acc.getBalance() >= amount) {
                acc.setBalance(acc.getBalance() - amount);
                return true;
            } else {
                System.out.println("insufficient funds");
            }
        }
        return false;
    }

    @Override
    public boolean changePassword(Account account, String newPassword) {
        Account acc = getAccount(account);
        if (Objects.nonNull(acc)) {
            if (acc.getPassword().equals(newPassword)) {
                System.out.println("New password is equal to old password :(");
            } else {
                acc.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }

    @Override
    public void removeAccount(Account account) {
        eWallet.getAccounts()
                .stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()) &&
                        acc.getPassword().equals(account.getPassword()))
                .findFirst()
                .ifPresent(acc -> {
                    System.out.println(acc.getUserName() + " has been removed :)");
                    System.out.println("See you soon :)");
                    eWallet.getAccounts().remove(acc);
                    System.exit(0);
                });
    }

    @Override
    public boolean transfer(Account account, String userName, double amount) {
        Account sender = getAccount(account);
        Account receiver = getAccountByUserName(userName);

        if (Objects.nonNull(sender) && Objects.nonNull(receiver)) {
            if (sender.getBalance() >= amount) {
                sender.setBalance(sender.getBalance() - amount);
                receiver.setBalance(receiver.getBalance() + amount);
                return true;
            } else {
                System.out.println("insufficient funds");
            }
        }
        return false;
    }

    @Override
    public void showAccountDetails(Account account) {
        Account acc = getAccount(account);
        if (Objects.nonNull(acc)) {
            System.out.println("1.username: " + acc.getUserName());
            System.out.println("2.Password: " + acc.getPassword());
            System.out.println("3.Balance: " + acc.getBalance());
            System.out.println("4.PhoneNumber: " + acc.getPhoneNumber());
            System.out.println("5.Age: " + acc.getAge());
        } else {
            System.out.println("invalid username or password :)");
        }
    }

    @Override
    public void deposit(Account account) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("pls enter amount");
        double amount = scanner.nextInt();

        boolean isDepositSuccess = deposit(account, amount);
        if (isDepositSuccess) {
            System.out.println("Deposit Success :)");
        } else {
            System.out.println("account not exist");
        }
    }

    @Override
    public void withdraw(Account account) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("pls enter amount to withdraw");
        double amount = scanner.nextDouble();

        boolean isWithdrawSuccess = withdraw(account, amount);
        if (isWithdrawSuccess) {
            System.out.println("Withdraw Success :)");
        } else {
            System.out.println("Withdraw Failed :(");
        }
    }

    @Override
    public void changePassword(Account account) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("pls enter new password");
        String newPassword = scanner.next();
        boolean isChangePasswordSuccess = changePassword(account, newPassword);
        if (isChangePasswordSuccess) {
            System.out.println("Change Password :)");
        } else {
            System.out.println("Failed to change password :(");
        }
    }

    @Override
    public void transfer(Account account) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("pls enter the username of the account you want to transfer");
        String userName = scanner.nextLine();
        System.out.println("pls enter amount to transfer");
        double amount = scanner.nextDouble();

        boolean isTransferSuccess = transfer(account, userName, amount);
        if (isTransferSuccess) {
            System.out.println("Transfer Success :)");
        } else {
            System.out.println("Failed to transfer :(");
        }
    }
}
