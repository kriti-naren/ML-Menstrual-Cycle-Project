package com.example.finalproject;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Predictor extends AppCompatActivity {
    Button predict_button, calendar_b2;
    TextView count, greeting, textView4, textView5;
    EditText begindate, enddate;

    private int[] getArray()
    {
        SharedPreferences preferences= getPreferences(MODE_PRIVATE);
        int[] pers_arr= new int[11];
        int i;
        for(i=0; i<11; i++)
        {
            pers_arr[i]= preferences.getInt("array_element_"+i, 28);
        }
        return pers_arr;
    }

    private void saveArray(int[] updated_arr)
    {
        SharedPreferences preferences= getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor editor= preferences.edit();
        int i;
        for(i=0;i<updated_arr.length; i++)
            editor.putInt("array_element_"+i, updated_arr[i]);
        editor.apply();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_predictor);

        Intent intent= getIntent();

        predict_button= (Button) findViewById(R.id.predict_button);
        calendar_b2= (Button) findViewById(R.id.calendar_b2);
        count= (TextView) findViewById(R.id.count);
        textView4= (TextView) findViewById(R.id.p_date);
        greeting = (TextView) findViewById(R.id.greeting);
        begindate = (EditText) findViewById(R.id.begindate);
        enddate= (EditText) findViewById(R.id.enddate);
        textView5= (TextView) findViewById(R.id.text_pdate);

        String gr = GreetingGenerator.generateGreeting();
        greeting.setText(gr);
        textView5.setVisibility(View.GONE);

        begindate.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s)
            {
                if(s.length()==2 || s.length()==5) s.append("/");
            }
        });

        enddate.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s)
            {
                if(s.length()==2 || s.length()==5) s.append("/");
            }
        });

        predict_button.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v) {
                float days = calculateDateDifference();

                RequestQueue requestQueue = Volley.newRequestQueue(Predictor.this);
                String url = "https://api-model-ccbb9ea3338a.herokuapp.com/predict";
                int[] arr = getArray();

                Map<String, Integer> params = new HashMap<>();
                params.put("a", arr[0]);
                params.put("b", arr[1]);
                params.put("c", arr[2]);
                params.put("d", arr[3]);
                params.put("e", arr[4]);
                params.put("f", arr[5]);
                params.put("g", arr[6]);
                params.put("h", arr[7]);
                params.put("i", arr[8]);
                params.put("j", arr[9]);
                params.put("k", arr[10]);


                JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, new JSONObject(params),
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                try {
                                    JSONArray resultArray = response.getJSONArray("prediction");
                                    double resultValue = (double) resultArray.getJSONArray(0).get(0);
                                    double p_date = Float.valueOf(days);
                                    p_date = p_date + (resultValue * 10000);
                                    int result = (int) p_date;

                                    for (int i = 0; i < arr.length - 1; i++) arr[i] = arr[i + 1];
                                    arr[arr.length - 1] = result;
                                    saveArray(arr);

                                    String pdate = predicted(result);
                                    textView5.setVisibility(View.VISIBLE);
                                    textView4.setText(pdate);
                                    count.setText(String.valueOf(result) + " days left until your next period");

                                    calendar_b2.setEnabled(true);

                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                Toast.makeText(Predictor.this, "Error " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }
                );
                requestQueue.add(request);
            }

            private float calculateDateDifference() {
                String dateString1 = begindate.getText().toString().trim();
                String dateString2 = enddate.getText().toString().trim();
                if (dateString1.isEmpty() || dateString2.isEmpty()) {
                    textView4.setText("Please enter both dates.");
                    return 0;
                }

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                dateFormat.setLenient(false);
                try {
                    Date date1 = dateFormat.parse(dateString1);
                    Date date2 = dateFormat.parse(dateString2);

                    long differenceMillis = date2.getTime() - date1.getTime();

                    long differenceDays = differenceMillis / (24 * 60 * 60 * 1000);
                    return differenceDays;
                } catch (ParseException e) {
                    e.printStackTrace();
                    textView4.setText("Error: Dates should be in DD/MM/YYYY format.");
                }
                return 0;
            }

            private String predicted(int days) {
                String dateString = enddate.getText().toString().trim();

                if (dateString.isEmpty()) {
                    textView4.setText("Please enter both dates.");
                    return "";
                }

                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                try {
                    Date pd = sdf.parse(dateString);
                    Calendar c = Calendar.getInstance();
                    c.setTime(pd);
                    c.set(Calendar.DAY_OF_YEAR, c.get(Calendar.DAY_OF_YEAR) + days);
                    Date newDate = c.getTime();
                    String newFormattedDate = sdf.format(newDate);
                    return newFormattedDate;
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            }

        });


        calendar_b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent displayIntent = new Intent(Predictor.this, com.example.finalproject.Calendar.class);
                displayIntent.putExtra("predictedDate", textView4.getText().toString());
                startActivity(displayIntent);
            }
        });
    }

    public void openHome(View v)
    {
        Intent intent= new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}