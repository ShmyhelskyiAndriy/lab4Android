package com.ldubgd.labs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FifthActivity extends AppCompatActivity {

    Button firstInterface;
    Button secondInterface;
    Button thirdInterface;
    Button fourthInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fifth_interface);

        firstInterface = findViewById(R.id.firstInterface);
        secondInterface = findViewById(R.id.secondInterface);
        thirdInterface = findViewById(R.id.thirdInterface);
        fourthInterface = findViewById(R.id.fourthInterface);

        firstInterface.setOnClickListener(v ->
                startActivity(new Intent(FifthActivity.this, MainActivity.class)));

        secondInterface.setOnClickListener(v ->
                startActivity(new Intent(FifthActivity.this, SecondActivity.class)));

        thirdInterface.setOnClickListener(v ->
                startActivity(new Intent(FifthActivity.this, ThirdActivity.class)));

        fourthInterface.setOnClickListener(v ->
                startActivity(new Intent(FifthActivity.this, FourthActivity.class)));
    }
}
