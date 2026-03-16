package com.example.finalproject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Predict_date {

        public static String addDaysToDate(String inputDate, int daysToAdd) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

            try {
                Date end_date = sdf.parse(inputDate);

                Calendar calendar = Calendar.getInstance();
                calendar.setTime(end_date);

                calendar.add(Calendar.DAY_OF_MONTH, daysToAdd);

                Date newDate = calendar.getTime();

                return sdf.format(newDate);

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

}
