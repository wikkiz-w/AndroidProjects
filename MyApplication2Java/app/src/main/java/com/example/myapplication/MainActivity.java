package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText weight, height;
    TextView textOut;
    Button btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        weight = findViewById(R.id.editWeight);
        height = findViewById(R.id.editHeight);
        textOut = findViewById(R.id.text);
        btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double w;
                try {
                    w = Double.parseDouble(weight.getText().toString());
                }catch (RuntimeException e){
                    return;
                }
                double h;
                try{
                    h = Double.parseDouble(height.getText().toString()) / 100;
                } catch (RuntimeException e){
                    return;
                }
                double resImt = w / (h*h);
                String resStr = String.format(Locale.US,"ИМТ: %.1f", resImt);

                if(resImt <= 16){
                    resStr += " - Выраженный дефицит массы тела";
                }else if(resImt <= 18.5){
                    resStr += " - Недостаточная (дефицит) масса тела";
                }else if(resImt <= 25){
                    resStr += " - Норма";
                }else if(resImt <= 30){
                    resStr += " - Избыточная масса тела (предожирение)";
                }else if(resImt <= 35) {
                    resStr += " - Ожирение первой степени";
                }else if(resImt <= 40) {
                    resStr += " - Ожирение второй степени";
                }else if(resImt > 40) {
                    resStr += " - Ожирение третьей степени";
                }

                textOut.setText(resStr);
            }
        });
        Log.d("MY_APP", "OnCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
    }
}