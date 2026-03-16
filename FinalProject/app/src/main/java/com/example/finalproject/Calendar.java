package com.example.finalproject;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.SharedPreferences;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Calendar extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefs";
    private static final String PREDICTED_DATE_KEY = "predictedDate";
    CalendarView calendarView;
    TextView date_view, textView3;
    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);
        calendarView= (CalendarView) findViewById(R.id.calendar);
        textView3= (TextView) findViewById(R.id.text_statement);
        date_view= (TextView) findViewById(R.id.date_view);


        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        String savedPredictedDate = sharedPreferences.getString(PREDICTED_DATE_KEY, "");
        String predictedDate = getIntent().getStringExtra("predictedDate");

        if (predictedDate != null && !predictedDate.isEmpty()) {
            date_view.setText(predictedDate);
            textView3.setText("Your next period is on");
            setCalendarDate(calendarView, predictedDate);
            savePredictedDate(predictedDate);
        } else if (!savedPredictedDate.isEmpty()) {
            date_view.setText(savedPredictedDate);
            textView3.setText("Your next period is on");
            setCalendarDate(calendarView, savedPredictedDate);
        } else {
            textView3.setText("No predicted date available");
        }
     }

    private void setCalendarDate(@NonNull CalendarView calendarView, @NonNull String predictedDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            String date_1 = predictedDate.substring(predictedDate.lastIndexOf(":") + 1).trim();

            Date pdate = sdf.parse(date_1);

            calendarView.setDate(pdate.getTime(), true, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void savePredictedDate(String predictedDate) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(PREDICTED_DATE_KEY, predictedDate);
        editor.apply();
    }
    public void openHome(View v)
    {
        Intent intent= new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}