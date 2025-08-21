package main.ewallet907.service.impl;

import main.ewallet907.service.ValidationService;

public class ValidationServiceImpl implements ValidationService {
    @Override
    public boolean isUserNameValid(String userName) {
            char FirstLetter = userName.charAt(0);
            boolean isCapital =  FirstLetter >= 65 && FirstLetter <= 90;
            if(!isCapital){ System.out.println("Username must start with capital letter."); return false; }
            if(userName.length() <=6) { System.out.println("Username must be greater than or equal 7."); return false; }

        return true;
    }

    @Override
    public boolean isPasswordValid(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

            if (!hasUpper) {
                System.out.println("Password must contain at least one uppercase letter.");
                return false;
            }
            if (!hasLower) {
                System.out.println("Password must contain at least one lowercase letter.");
                return false;
            }
            if (!hasDigit) {
                System.out.println("Password must contain at least one digit.");
                return false;
            }
            if (!hasSpecial) {
                System.out.println("Password must contain at least one special character.");
                return false;
            }
            if(password.length()<=6){ System.out.println("Password must be 7 characters or more."); return false;}

        return true;
    }

    @Override
    public boolean isAgeValid(Integer age) {
            if(age <= 19) {
                System.out.println("Age must be greater than or equal to 19.");
                return false;
            }

        return true;
    }

    @Override
    public boolean isPhoneNumberValid(String phoneNumber) {
            boolean valid = phoneNumber.startsWith("20") && phoneNumber.length() == 12 ;
            if(!valid) {
                System.out.println("Phone number must start with 20 and length is 12.");
                return false;
            }
        return true;
    }
}
