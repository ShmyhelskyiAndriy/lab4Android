package com.ldubgd.labs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    Button firstInterface;
    Button secondInterface;
    Button fourthInterface;
    Button fifthInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.third_interface);

        firstInterface = findViewById(R.id.firstInterface);
        secondInterface = findViewById(R.id.secondInterface);
        fourthInterface = findViewById(R.id.fourthInterface);
        fifthInterface = findViewById(R.id.fifthInterface);

        firstInterface.setOnClickListener(v ->
                startActivity(new Intent(ThirdActivity.this, MainActivity.class)));

        secondInterface.setOnClickListener(v ->
                startActivity(new Intent(ThirdActivity.this, SecondActivity.class)));

        fourthInterface.setOnClickListener(v ->
                startActivity(new Intent(ThirdActivity.this, FourthActivity.class)));

        fifthInterface.setOnClickListener(v ->
                startActivity(new Intent(ThirdActivity.this, FifthActivity.class)));
    }
}
