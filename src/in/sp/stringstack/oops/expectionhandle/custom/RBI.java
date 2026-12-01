package in.sp.stringstack.oops.expectionhandle.custom;

import java.util.Scanner;

class InvalidPinException extends Exception {
    @Override
    public String getMessage() {
        return "Card Block";
    }
}

class ATMClass {
    int pin = 4545;
    int cpin;

    void acceptInput() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Pin:");
        cpin = scan.nextInt();
    }

    void verifyPin() throws Exception {
        if (pin == cpin) {
            System.out.println("Collect your Money");
        } else {
            System.out.println("Invalid Pin Number");
            InvalidPinException invalPin = new InvalidPinException();
            throw invalPin;
        }
    }
}

class Bank {
    void init() {
        ATMClass atm = new ATMClass();
        try {
            atm.acceptInput();
            atm.verifyPin();
        } catch (Exception e) {
            try {
                atm.acceptInput();
                atm.verifyPin();
            } catch (Exception f){
                try {
                    atm.acceptInput();
                    atm.verifyPin();
                }catch (Exception c){
                    c.printStackTrace();
                }
            }
        }
    }
}

public class RBI {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.init();
    }
}
