package com.customer.main;

public class StringUtils {


    public static String trimText(String text) {
        return text.trim();
    }


    public static String normalize(String text) {
        return text.trim().toLowerCase();
    }

    public static String[] splitName(String fullName) {
        return fullName.trim().split("\\s+");
    }


    public static String maskPhone(String phone) {

        if (phone.length() <= 4)
            return phone;

        return "*".repeat(phone.length() - 4)
                + phone.substring(phone.length() - 4);
    }

}