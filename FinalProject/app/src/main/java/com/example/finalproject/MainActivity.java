package com.example.finalproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView main_greeting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openActivity(View v)
    {
        Intent intent= new Intent(this, Calendar.class);
        startActivity(intent);
    }

    public void openContact(View v)
    {
        Intent intent= new Intent(this, Contact.class);
        startActivity(intent);
    }
    public void openPredictor(View v)
    {
        Intent intent= new Intent(this, Predictor.class);
        startActivity(intent);
    }

    public void openQnA(View v)
    {
        Intent intent= new Intent(this, QnA.class);
        startActivity(intent);
    }
}