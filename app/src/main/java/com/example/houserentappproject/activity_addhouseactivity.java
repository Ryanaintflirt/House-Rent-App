package com.example.houserentappproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class activity_addhouseactivity extends AppCompatActivity {
    private EditText name, number, rent, city, address, remark, reporterName, reporterEmail;
    private Spinner typeSp, bedroomsSp, furnitureSp;
    private Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addhouseactivity);
        name = findViewById(R.id.ownernameet);
        number = findViewById(R.id.ownernumberet);
        typeSp = findViewById(R.id.housetypesp);
        rent = findViewById(R.id.rentamountet);
        city = findViewById(R.id.cityet);
        address = findViewById(R.id.addresset);
        bedroomsSp = findViewById(R.id.bedroomssp);
        furnitureSp = findViewById(R.id.furnituresp);
        remark = findViewById(R.id.remarket);
        reporterName = findViewById(R.id.reporternameet);
        reporterEmail = findViewById(R.id.reporteremailet);
        btn = findViewById(R.id.addhousebtn);

        ArrayAdapter<CharSequence> propertyAdapter = ArrayAdapter.createFromResource(this,
                R.array.property_type_options, android.R.layout.simple_spinner_item);
        propertyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        typeSp.setAdapter(propertyAdapter);

        ArrayAdapter<CharSequence> bedroomsAdapter = ArrayAdapter.createFromResource(this,
                R.array.bedrooms_options, android.R.layout.simple_spinner_item);
        bedroomsAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bedroomsSp.setAdapter(bedroomsAdapter);

        ArrayAdapter<CharSequence> furnitureAdapter = ArrayAdapter.createFromResource(this,
                R.array.furniture_type_options, android.R.layout.simple_spinner_item);
        furnitureAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        furnitureSp.setAdapter(furnitureAdapter);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ownerName = name.getText().toString().trim();
                String ownerPhone = number.getText().toString().trim();
                String propertyType = String.valueOf(typeSp.getSelectedItem());
                String rentPriceStr = rent.getText().toString().trim();
                String cityStr = city.getText().toString().trim();
                String addressStr = address.getText().toString().trim();
                String bedroomsStr = String.valueOf(bedroomsSp.getSelectedItem());
                String furnitureType = String.valueOf(furnitureSp.getSelectedItem());
                String remarkStr = remark.getText().toString().trim();
                String reporterNameStr = reporterName.getText().toString().trim();
                String reporterEmailStr = reporterEmail.getText().toString().trim();

                if (ownerName.isEmpty()) { name.setError("Required"); name.requestFocus(); return; }
                if (ownerPhone.isEmpty()) { number.setError("Required"); number.requestFocus(); return; }
                if (typeSp.getSelectedItemPosition() == 0) { Toast.makeText(activity_addhouseactivity.this, "Select property type", Toast.LENGTH_SHORT).show(); typeSp.requestFocus(); return; }
                if (rentPriceStr.isEmpty()) { rent.setError("Required"); rent.requestFocus(); return; }
                if (cityStr.isEmpty()) { city.setError("Required"); city.requestFocus(); return; }
                if (bedroomsSp.getSelectedItemPosition() == 0) { Toast.makeText(activity_addhouseactivity.this, "Select bedrooms", Toast.LENGTH_SHORT).show(); bedroomsSp.requestFocus(); return; }
                if (furnitureSp.getSelectedItemPosition() == 0) { Toast.makeText(activity_addhouseactivity.this, "Select furniture type", Toast.LENGTH_SHORT).show(); furnitureSp.requestFocus(); return; }

                double rentPrice;
                try { rentPrice = Double.parseDouble(rentPriceStr); }
                catch (NumberFormatException e) { rent.setError("Invalid amount"); rent.requestFocus(); return; }

                String referenceNumber = "REF-" + System.currentTimeMillis();
                String dateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

                DBHelper dbHelper = new DBHelper(activity_addhouseactivity.this);
                int userId = -1;

                boolean ok = dbHelper.addRental(
                        referenceNumber,
                        propertyType,
                        bedroomsStr,
                        dateTime,
                        rentPrice,
                        furnitureType,
                        remarkStr,
                        reporterNameStr,
                        reporterEmailStr,
                        cityStr,
                        addressStr,
                        ownerName,
                        ownerPhone,
                        userId
                );

                if (ok) {
                    Toast.makeText(activity_addhouseactivity.this, "Rental added", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(activity_addhouseactivity.this, "Failed to add rental", Toast.LENGTH_SHORT).show();
                }

            }
        });


    }
}