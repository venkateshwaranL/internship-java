package in.sp.stringstack.oops.expectionhandle.custom;

public class VerifyPin extends Exception {
    @Override
    public String getMessage() {
        return "Invalid Pin";
    }
}
