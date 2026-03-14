package lk.pearlco.boatreservation.dto;

public class OtpDto {
    private String email;
    private String otpCode;

    public OtpDto(String email, String otpCode) {
        this.email = email;
        this.otpCode = otpCode;
    }

    public String getEmail() { return email; }
    public String getOtpCode() { return otpCode; }
}