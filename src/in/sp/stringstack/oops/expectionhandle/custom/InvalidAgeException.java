package in.sp.stringstack.oops.expectionhandle.custom;

public class InvalidAgeException extends Exception {
    @Override
    public String getMessage() {
        return "You are not Eligible to Vote";
    }
}
