package com.example.houserentappproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class activity_selectcity extends AppCompatActivity {
    CardView cv_yangon ;
    CardView cv_mandalay;
    CardView cv_naypyitaw;
    FloatingActionButton backButton;
    CardView cv_taunggyi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selectcity);

        cv_yangon = findViewById(R.id.cv_img_yangon);
        cv_mandalay = findViewById(R.id.cv_img_mandalay);
        cv_taunggyi = findViewById(R.id.cv_img_taunggyi);
        cv_naypyitaw = findViewById(R.id.cv_img_naypyitaw);
        backButton = findViewById(R.id.Back);

        cv_yangon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent dir = new Intent(getApplicationContext() , activity_house_listing.class);
                startActivity(dir);
            }
        });

        View.OnClickListener comingSoonClick = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(activity_selectcity.this, "Coming soon: Not available yet", Toast.LENGTH_SHORT).show();
            }
        };

        cv_mandalay.setOnClickListener(comingSoonClick);
        cv_taunggyi.setOnClickListener(comingSoonClick);
        cv_naypyitaw.setOnClickListener(comingSoonClick);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity_selectcity.this, activity_login_user.class);
                startActivity(intent);
                finish();
            }
        });
    }
}