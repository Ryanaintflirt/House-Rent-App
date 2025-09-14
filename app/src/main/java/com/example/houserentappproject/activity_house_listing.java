package com.example.houserentappproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.database.Cursor;
import java.util.ArrayList;
import android.widget.TextView;

public class activity_house_listing extends AppCompatActivity {
    private FloatingActionButton logout;
    private RecyclerView recyclerView;
    private MyUserAdapter adapter;
    private ArrayList<House> houseList = new ArrayList<>();
    private TextView emptyView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_house_listing);

        recyclerView = findViewById(R.id.recycleriewRentals);
        emptyView = findViewById(R.id.emptyView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MyUserAdapter(this, houseList);
        recyclerView.setAdapter(adapter);

        loadAvailableRentals();

        logout = findViewById(R.id.Logout);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                Intent intent = new Intent(activity_house_listing.this, activity_selectcity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadAvailableRentals() {
        houseList.clear();
        DBHelper dbHelper = new DBHelper(this);
        Cursor cursor = dbHelper.getAvailableRentals();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                House house = new House();
                house.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                house.setReferenceNumber(cursor.getString(cursor.getColumnIndexOrThrow("reference_number")));
                house.setPropertyType(cursor.getString(cursor.getColumnIndexOrThrow("property_type")));
                house.setBedrooms(cursor.getString(cursor.getColumnIndexOrThrow("bedrooms")));
                house.setDateTime(cursor.getString(cursor.getColumnIndexOrThrow("date_time")));
                house.setRentPrice(cursor.getDouble(cursor.getColumnIndexOrThrow("rent_price")));
                house.setFurnitureType(cursor.getString(cursor.getColumnIndexOrThrow("furniture_type")));
                house.setRemark(cursor.getString(cursor.getColumnIndexOrThrow("remark")));
                house.setReporterName(cursor.getString(cursor.getColumnIndexOrThrow("reporter_name")));
                house.setReporterEmail(cursor.getString(cursor.getColumnIndexOrThrow("reporter_email")));
                house.setCity(cursor.getString(cursor.getColumnIndexOrThrow("city")));
                house.setAddress(cursor.getString(cursor.getColumnIndexOrThrow("address")));
                house.setOwnerName(cursor.getString(cursor.getColumnIndexOrThrow("owner_name")));
                house.setOwnerPhone(cursor.getString(cursor.getColumnIndexOrThrow("owner_phone")));
                house.setAvailable(cursor.getInt(cursor.getColumnIndexOrThrow("is_available")) == 1);
                house.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));
                houseList.add(house);
            }
            cursor.close();
        }
        if (houseList.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
        adapter.notifyDataSetChanged();
    }
}
