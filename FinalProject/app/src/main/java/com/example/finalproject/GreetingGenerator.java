package com.example.finalproject;

import java.util.Calendar;

public class GreetingGenerator {

    public static String generateGreeting() {
        // Get the current time
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        int hourOfDay = calendar.get(Calendar.HOUR_OF_DAY);

        // Customize the greeting based on the time of the day
        String greeting;
        if (hourOfDay >= 0 && hourOfDay < 12) {
            greeting = "Good morning";
        } else if (hourOfDay >= 12 && hourOfDay < 18) {
            greeting = "Good afternoon";
        } else {
            greeting = "Good evening";
        }

        return greeting;
    }
}
