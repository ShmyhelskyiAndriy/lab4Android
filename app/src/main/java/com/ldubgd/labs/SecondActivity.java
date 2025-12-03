package com.ldubgd.labs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    Button firstInterface;
    Button thirdInterface;
    Button fourthInterface;
    Button fifthInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_interface);

        firstInterface = findViewById(R.id.firstInterface);
        thirdInterface = findViewById(R.id.thirdInterface);
        fourthInterface = findViewById(R.id.fourthInterface);
        fifthInterface = findViewById(R.id.fifthInterface);

        firstInterface.setOnClickListener(v ->
                startActivity(new Intent(SecondActivity.this, MainActivity.class)));

        thirdInterface.setOnClickListener(v ->
                startActivity(new Intent(SecondActivity.this, ThirdActivity.class)));

        fourthInterface.setOnClickListener(v ->
                startActivity(new Intent(SecondActivity.this, FourthActivity.class)));

        fifthInterface.setOnClickListener(v ->
                startActivity(new Intent(SecondActivity.this, FifthActivity.class)));
    }
}
