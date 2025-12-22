package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OtpApiUtil {

    public static String fetchOtp(String baseUrl, String email) {

        String apiUrl = baseUrl + "/api/v1/core/user/GetMail?emailId=" + email;

        System.out.println("Fetching OTP for: " + email);


        try {
            Response response = RestAssured.get(apiUrl);

            if (response.getStatusCode() == 200) {
                String otp = response.getBody().asString().trim();
                if (otp != null && otp.length() >= 4 && otp.length() <= 6) {
                    System.out.println("OTP fetched: " + otp);
                    return otp;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        throw new RuntimeException("OTP not received for email: " + email);
    }
    
}
