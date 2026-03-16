package com.example.finalproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class QnA extends AppCompatActivity {

    ArrayList<Model> arrayList;
    RecyclerView recyclerView;
    Adapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qna);
        recyclerView=findViewById(R.id.recycler_view);
        arrayList= new ArrayList<>();

        arrayList.add(new Model("What are the common \nsymptoms for PMS (Premenstrual Syndrome)?","Mood swings, bloating, breast tenderness, cravings, exhaustion, and irritability are some of the symptoms of PMS. These symptoms can occur in the days leading up to menstruation.", false));
        arrayList.add(new Model("Is it normal to experience changes in menstrual flow over time?","Yes, it's normal for menstrual flow to vary throughout life. Factors such as age, stress, hormonal changes, and lifestyle can influence the intensity and duration of menstrual bleeding.", false));
        arrayList.add(new Model("How can I predict my menstrual cycle?","You can predict your menstrual cycle by logging the start and end dates of the periods on the calendar.", false));
        arrayList.add(new Model("How long is a typical menstrual cycle?","The menstrual cycle can last anywhere from 21 to 35 days, with an average of 28 days. It's crucial to note that every cycle is unique.", false));
        arrayList.add(new Model("How can I manage menstrual cramps?","Try using heat therapy, regular exercise, and relaxation techniques to treat period cramps. If serious, seek medical advice from a qualified specialist.", false));
        arrayList.add(new Model("What are the benefits of \ntracking my menstrual cycle ?","Tracking your menstrual cycles to change throughout a person's life due to factors such as age, stress, hormonal fluctuations and underlying health conditions.", false));

        adapter= new Adapter(arrayList, QnA.this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();


    }

    public void openHome(View v)
    {
        Intent intent= new Intent(this, MainActivity.class);
        startActivity(intent);
    }

}


