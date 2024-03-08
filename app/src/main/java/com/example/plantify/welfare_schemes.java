package com.example.plantify;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class welfare_schemes extends AppCompatActivity {

    TextView link_one, link_two, link_three, link_four, link_five, link_six, link_seven, link_eight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welfare_schemes);

        link_one = findViewById(R.id.link_one);
        link_two = findViewById(R.id.link_two);
        link_three = findViewById(R.id.link_three);
        link_four = findViewById(R.id.link_four);
        link_five = findViewById(R.id.link_five);
        link_six = findViewById(R.id.link_six);
        link_seven = findViewById(R.id.link_seven);
        link_eight = findViewById(R.id.link_eight);
        
        link_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://krishi.maharashtra.gov.in/"));
                startActivity(intent);
            }
        });

        link_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.mahabeej.com/"));
                startActivity(intent);
            }
        });

        // For link_two
        link_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.mahabeej.com/"));
                startActivity(intent);
            }
        });

// For link_three
        link_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.msamb.com/"));
                startActivity(intent);
            }
        });

// For link_four
        link_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://mahadhan.co.in/"));
                startActivity(intent);
            }
        });

// For link_five
        link_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://mkisan.gov.in/"));
                startActivity(intent);
            }
        });

// For link_six
        link_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://agmarknet.gov.in/"));
                startActivity(intent);
            }
        });

// For link_seven
        link_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.india.gov.in/topics/agriculture"));
                startActivity(intent);
            }
        });

// For link_eight
        link_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.enam.gov.in/web/"));
                startActivity(intent);
            }
        });






    }




}