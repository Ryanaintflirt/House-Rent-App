package com.example.houserentappproject;

import android.app.AlertDialog;
import android.database.Cursor;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.ArrayList;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {
    private Button addhouse;
    private Button Viewhousebtn;

    private Button Updatehouse;
    private Button Deletehouse;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);
        addhouse = findViewById(R.id.addhousebtn);
        Viewhousebtn = findViewById(R.id.Viewhousebtn);
        Updatehouse = findViewById(R.id.Updatehousebtn);
        Deletehouse = findViewById(R.id.Deletehousebtn);

        Intent intent = new Intent(AdminActivity.this, activity_addhouseactivity.class);
        addhouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
            }
        });

        Viewhousebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent viewIntent = new Intent(AdminActivity.this, activity_viewhouseactivity.class);
                startActivity(viewIntent);
            }
        });

        Updatehouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Build a spinner with available reference numbers
                final Spinner spinner = new Spinner(AdminActivity.this);

                ArrayList<String> refs = new ArrayList<>();
                refs.add("Select reference number");
                DBHelper db = new DBHelper(AdminActivity.this);
                Cursor c = db.getAllRentals();
                if (c != null) {
                    while (c.moveToNext()) {
                        String r = c.getString(c.getColumnIndexOrThrow("reference_number"));
                        if (!TextUtils.isEmpty(r)) refs.add(r);
                    }
                    c.close();
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(AdminActivity.this, android.R.layout.simple_spinner_item, refs);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);

                new AlertDialog.Builder(AdminActivity.this)
                        .setTitle("Select Reference Number")
                        .setView(spinner)
                        .setPositiveButton("Continue", (dialog, which) -> {
                            int pos = spinner.getSelectedItemPosition();
                            if (pos > 0) {
                                String selected = (String) spinner.getItemAtPosition(pos);
                                Intent viewIntent = new Intent(AdminActivity.this, activity_updatehouseactivity.class);
                                viewIntent.putExtra("reference_number", selected);
                                startActivity(viewIntent);
                            }
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        Deletehouse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Spinner spinner = new Spinner(AdminActivity.this);

                ArrayList<String> refs = new ArrayList<>();
                refs.add("Select reference number");
                DBHelper db = new DBHelper(AdminActivity.this);
                Cursor c = db.getAllRentals();
                if (c != null) {
                    while (c.moveToNext()) {
                        String r = c.getString(c.getColumnIndexOrThrow("reference_number"));
                        if (!TextUtils.isEmpty(r)) refs.add(r);
                    }
                    c.close();
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(AdminActivity.this, android.R.layout.simple_spinner_item, refs);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);

                new AlertDialog.Builder(AdminActivity.this)
                        .setTitle("Delete House")
                        .setView(spinner)
                        .setPositiveButton("Select", (dialog, which) -> {
                            int pos = spinner.getSelectedItemPosition();
                            if (pos > 0) {
                                String selected = (String) spinner.getItemAtPosition(pos);

                                new AlertDialog.Builder(AdminActivity.this)
                                        .setTitle("Confirm Delete")
                                        .setMessage("Are you sure you want to delete house " + selected + "?")
                                        .setPositiveButton("Delete", (d, w) -> {
                                            Cursor cur = db.getRentalByReferenceNumber(selected);
                                            if (cur != null && cur.moveToFirst()) {
                                                int id = cur.getInt(cur.getColumnIndexOrThrow("id"));
                                                cur.close();
                                                boolean ok = db.deleteRental(id);
                                                Toast.makeText(AdminActivity.this, ok ? "Deleted" : "Delete failed", Toast.LENGTH_SHORT).show();
                                            } else {
                                                if (cur != null) cur.close();
                                                Toast.makeText(AdminActivity.this, "Reference not found", Toast.LENGTH_SHORT).show();
                                            }
                                        })
                                        .setNegativeButton("Cancel", null)
                                        .show();
                            }
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });
    }
}