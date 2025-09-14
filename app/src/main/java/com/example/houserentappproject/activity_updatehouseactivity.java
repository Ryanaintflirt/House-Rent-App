package com.example.houserentappproject;

import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.houserentappproject.R;

public class activity_updatehouseactivity extends AppCompatActivity {

    private EditText referenceEt, ownerNameEt, ownerNumberEt, rentAmountEt, cityEt, addressEt,
            remarkEt, reporterNameEt, reporterEmailEt;
    private Spinner houseTypeSp, bedroomsSp, furnitureSp;
    private Button updateBtn;

    private DBHelper dbHelper;
    private int rentalId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_updatehouseactivity);

        dbHelper = new DBHelper(this);

        referenceEt = findViewById(R.id.referenceet);
        ownerNameEt = findViewById(R.id.ownernameet);
        ownerNumberEt = findViewById(R.id.ownernumberet);
        rentAmountEt = findViewById(R.id.rentamountet);
        houseTypeSp = findViewById(R.id.housetypesp);
        cityEt = findViewById(R.id.cityet);
        addressEt = findViewById(R.id.addresset);
        remarkEt = findViewById(R.id.remarket);
        reporterNameEt = findViewById(R.id.reporternameet);
        reporterEmailEt = findViewById(R.id.reporteremailet);
        bedroomsSp = findViewById(R.id.bedroomssp);
        furnitureSp = findViewById(R.id.furnituresp);
        updateBtn = findViewById(R.id.updatehousebtn);



        // Setup spinners
        ArrayAdapter<CharSequence> propertyAdapter = ArrayAdapter.createFromResource(this,
                R.array.property_type_options, android.R.layout.simple_spinner_item);
        propertyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        houseTypeSp.setAdapter(propertyAdapter);

        ArrayAdapter<CharSequence> bedroomsAdapter = ArrayAdapter.createFromResource(this,
                R.array.bedrooms_options, android.R.layout.simple_spinner_item);
        bedroomsAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bedroomsSp.setAdapter(bedroomsAdapter);

        ArrayAdapter<CharSequence> furnitureAdapter = ArrayAdapter.createFromResource(this,
                R.array.furniture_type_options, android.R.layout.simple_spinner_item);
        furnitureAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        furnitureSp.setAdapter(furnitureAdapter);

        // Load data either by reference number passed via intent
        String referenceNumber = getIntent().getStringExtra("reference_number");
        if (!TextUtils.isEmpty(referenceNumber)) {
            loadRental(referenceNumber);
        } else {
            Toast.makeText(this, "No reference number provided", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleUpdate();
            }
        });
    }

    private void loadRental(String referenceNumber) {
        Cursor cursor = dbHelper.getRentalByReferenceNumber(referenceNumber);
        if (cursor != null && cursor.moveToFirst()) {
            rentalId = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String ref = cursor.getString(cursor.getColumnIndexOrThrow("reference_number"));
            String propertyType = cursor.getString(cursor.getColumnIndexOrThrow("property_type"));
            String bedrooms = cursor.getString(cursor.getColumnIndexOrThrow("bedrooms"));
            double rentPrice = cursor.getDouble(cursor.getColumnIndexOrThrow("rent_price"));
            String furnitureType = cursor.getString(cursor.getColumnIndexOrThrow("furniture_type"));
            String remark = cursor.getString(cursor.getColumnIndexOrThrow("remark"));
            String reporterName = cursor.getString(cursor.getColumnIndexOrThrow("reporter_name"));
            String reporterEmail = cursor.getString(cursor.getColumnIndexOrThrow("reporter_email"));
            String city = cursor.getString(cursor.getColumnIndexOrThrow("city"));
            String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
            String ownerName = cursor.getString(cursor.getColumnIndexOrThrow("owner_name"));
            String ownerPhone = cursor.getString(cursor.getColumnIndexOrThrow("owner_phone"));

            referenceEt.setText(ref);
            ownerNameEt.setText(ownerName);
            ownerNumberEt.setText(ownerPhone);
            rentAmountEt.setText(String.valueOf(rentPrice));
            cityEt.setText(city);
            addressEt.setText(address);
            remarkEt.setText(remark);
            reporterNameEt.setText(reporterName);
            reporterEmailEt.setText(reporterEmail);

            setSpinnerSelection(houseTypeSp, propertyType);
            setSpinnerSelection(bedroomsSp, bedrooms);
            setSpinnerSelection(furnitureSp, furnitureType);

            cursor.close();
        } else {
            if (cursor != null) cursor.close();
            Toast.makeText(this, "Rental not found", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setSpinnerSelection(Spinner spinner, String value) {
        if (value == null) return;
        ArrayAdapter adapter = (ArrayAdapter) spinner.getAdapter();
        for (int i = 0; i < adapter.getCount(); i++) {
            if (value.equalsIgnoreCase(String.valueOf(adapter.getItem(i)))) {
                spinner.setSelection(i);
                return;
            }
        }
    }

    private void handleUpdate() {
        if (rentalId == -1) {
            Toast.makeText(this, "Invalid rental id", Toast.LENGTH_SHORT).show();
            return;
        }

        String referenceNumber = referenceEt.getText().toString(); // read-only in UI, preserved here
        String ownerName = ownerNameEt.getText().toString().trim();
        String ownerPhone = ownerNumberEt.getText().toString().trim();
        String propertyType = String.valueOf(houseTypeSp.getSelectedItem());
        String bedrooms = String.valueOf(bedroomsSp.getSelectedItem());
        String rentStr = rentAmountEt.getText().toString().trim();
        String city = cityEt.getText().toString().trim();
        String address = addressEt.getText().toString().trim();
        String furnitureType = String.valueOf(furnitureSp.getSelectedItem());
        String remark = remarkEt.getText().toString().trim();
        String reporterName = reporterNameEt.getText().toString().trim();
        String reporterEmail = reporterEmailEt.getText().toString().trim();

        if (TextUtils.isEmpty(ownerName)) { ownerNameEt.setError("Required"); ownerNameEt.requestFocus(); return; }
        if (TextUtils.isEmpty(ownerPhone)) { ownerNumberEt.setError("Required"); ownerNumberEt.requestFocus(); return; }
        if (houseTypeSp.getSelectedItemPosition() == 0) { Toast.makeText(this, "Select house type", Toast.LENGTH_SHORT).show(); houseTypeSp.requestFocus(); return; }
        if (TextUtils.isEmpty(rentStr)) { rentAmountEt.setError("Required"); rentAmountEt.requestFocus(); return; }
        if (TextUtils.isEmpty(city)) { cityEt.setError("Required"); cityEt.requestFocus(); return; }
        if (bedroomsSp.getSelectedItemPosition() == 0) { Toast.makeText(this, "Select bedrooms", Toast.LENGTH_SHORT).show(); bedroomsSp.requestFocus(); return; }
        if (furnitureSp.getSelectedItemPosition() == 0) { Toast.makeText(this, "Select furniture", Toast.LENGTH_SHORT).show(); furnitureSp.requestFocus(); return; }

        double rentPrice;
        try {
            rentPrice = Double.parseDouble(rentStr);
        } catch (NumberFormatException e) {
            rentAmountEt.setError("Invalid amount");
            rentAmountEt.requestFocus();
            return;
        }

        // Keep existing date_time; we won't change it here. Pass null to preserve? updateRental requires date time. We'll reuse current text if available via DB load; simplest is to not change: retrieve again now.
        String currentDateTime = null;
        Cursor c = dbHelper.getRentalByReferenceNumber(referenceNumber);
        if (c != null && c.moveToFirst()) {
            currentDateTime = c.getString(c.getColumnIndexOrThrow("date_time"));
            c.close();
        }

        boolean ok = dbHelper.updateRental(
                rentalId,
                referenceNumber,
                propertyType,
                bedrooms,
                currentDateTime == null ? "" : currentDateTime,
                rentPrice,
                furnitureType,
                remark,
                reporterName,
                reporterEmail,
                city,
                address,
                ownerName,
                ownerPhone
        );

        if (ok) {
            Toast.makeText(this, "House updated", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Update failed", Toast.LENGTH_SHORT).show();
        }
    }
}
