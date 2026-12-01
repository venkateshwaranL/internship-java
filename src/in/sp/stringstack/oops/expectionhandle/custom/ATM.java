package in.sp.stringstack.oops.expectionhandle.custom;

public class ATM {
    int pin = 4545;
    int customerPin;

    void acceptPin(int customerPin) throws Exception{
        this.customerPin = customerPin;
        if(pin==this.customerPin){
            System.out.println("Pin Correct");
        }else {
           VerifyPin v = new VerifyPin();
           throw v;
        }
    }
}
