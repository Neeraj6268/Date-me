package com.myapp.utility;
import java.util.Random;
public class OtpUtility {
    public static Integer generateOTP(int length) {
        Integer number=5634;
        // Define the characters allowed in the OTP
        String allowedChars = "0123456789";

        // Create a StringBuilder to store the OTP
        StringBuilder otp = new StringBuilder();

        // Create a Random object
        Random random = new Random();

        // Generate the OTP by appending random characters from the allowedChars string
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(allowedChars.length());
            otp.append(allowedChars.charAt(index));
        }

        // Convert the StringBuilder to a String and return the OTP
         String temp= otp.toString();
        try {
             number = Integer.parseInt(temp);
        } catch (NumberFormatException e) {
            System.err.println("Invalid integer format");
        }
        if(number<1000){
            number += 1000;
        }
        return number;
    }
}
