package com.example.houserentappproject;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {
    Context context;
    ArrayList<House> list;

    public MyAdapter(Context context, ArrayList<House> list) {
        this.context = context;
        this.list = list;
    }
    
    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item, parent, false);
        return new MyViewHolder(v);
    }
    
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        House house = list.get(position);
        
        // Show reference number for everyone
        if (!TextUtils.isEmpty(house.getReferenceNumber())) {
            holder.referenceNumberRow.setVisibility(View.VISIBLE);
            holder.referenceNumber.setText(house.getReferenceNumber());
        } else {
            holder.referenceNumberRow.setVisibility(View.GONE);
        }
        
        // Basic house information - always show
        holder.houseType.setText(TextUtils.isEmpty(house.getPropertyType()) ? "Not specified" : house.getPropertyType());
        holder.bedrooms.setText(TextUtils.isEmpty(house.getBedrooms()) ? "Not specified" : house.getBedrooms());
        holder.rentAmount.setText(String.valueOf(house.getRentPrice()) + " MMK PER MONTH");
        holder.city.setText(TextUtils.isEmpty(house.getCity()) ? "Not specified" : house.getCity());
        
        // Owner information - always show
        holder.ownerName.setText(TextUtils.isEmpty(house.getOwnerName()) ? "Not specified" : house.getOwnerName());
        holder.ownerNumber.setText(TextUtils.isEmpty(house.getOwnerPhone()) ? "Not specified" : house.getOwnerPhone());

        // Address - show if available, hide section if empty
        if (!TextUtils.isEmpty(house.getAddress())) {
            holder.addressRow.setVisibility(View.VISIBLE);
            holder.address.setText(house.getAddress());
        } else {
            holder.addressRow.setVisibility(View.GONE);
        }
        
        // Furniture Type - show if available, hide section if empty
        if (!TextUtils.isEmpty(house.getFurnitureType())) {
            holder.furnitureRow.setVisibility(View.VISIBLE);
            holder.furnitureType.setText(house.getFurnitureType());
        } else {
            holder.furnitureRow.setVisibility(View.GONE);
        }
        
        // Date Listed - show if available, hide section if empty
        if (!TextUtils.isEmpty(house.getDateTime())) {
            holder.dateRow.setVisibility(View.VISIBLE);
            holder.dateTime.setText(house.getDateTime());
        } else {
            holder.dateRow.setVisibility(View.GONE);
        }
        
        // Reporter Information - show section if any reporter info exists
        boolean hasReporterName = !TextUtils.isEmpty(house.getReporterName());
        boolean hasReporterEmail = !TextUtils.isEmpty(house.getReporterEmail());
        
        if (hasReporterName || hasReporterEmail) {
            holder.reporterSection.setVisibility(View.VISIBLE);
            holder.reporterName.setText(hasReporterName ? house.getReporterName() : "Not specified");
            holder.reporterEmail.setText(hasReporterEmail ? house.getReporterEmail() : "Not specified");
        } else {
            holder.reporterSection.setVisibility(View.GONE);
        }
        
        // Remarks - show if available, hide section if empty
        if (!TextUtils.isEmpty(house.getRemark())) {
            holder.remarkSection.setVisibility(View.VISIBLE);
            holder.remark.setText(house.getRemark());
        } else {
            holder.remarkSection.setVisibility(View.GONE);
        }
        
        // Availability status
        if (house.isAvailable()) {
            holder.availabilityStatus.setText("AVAILABLE");
            holder.availabilityStatus.setBackgroundResource(android.R.color.holo_green_dark);
        } else {
            holder.availabilityStatus.setText("NOT AVAILABLE");
            holder.availabilityStatus.setBackgroundResource(android.R.color.holo_red_dark);
        }
    }
    
    @Override
    public int getItemCount() {
        return list.size();
    }
    
    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView houseType, bedrooms, rentAmount, city, address, furnitureType, dateTime, referenceNumber;
        TextView ownerName, ownerNumber, reporterName, reporterEmail, remark, availabilityStatus;
        View addressRow, furnitureRow, dateRow, reporterSection, remarkSection, referenceNumberRow;
        
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            // Reference number (visible to everyone)
            referenceNumber = itemView.findViewById(R.id.referenceNumberTv);
            referenceNumberRow = itemView.findViewById(R.id.referenceNumberRow);
            
            // Basic house information
            houseType = itemView.findViewById(R.id.housetypetv);
            bedrooms = itemView.findViewById(R.id.bedroomsTv);
            rentAmount = itemView.findViewById(R.id.rentamounttv);
            city = itemView.findViewById(R.id.citytv);
            address = itemView.findViewById(R.id.addressTv);
            furnitureType = itemView.findViewById(R.id.furnitureTypeTv);
            dateTime = itemView.findViewById(R.id.dateTimeTv);
            
            // Rows/sections for conditional visibility
            addressRow = itemView.findViewById(R.id.addressRow);
            furnitureRow = itemView.findViewById(R.id.furnitureRow);
            dateRow = itemView.findViewById(R.id.dateRow);
            reporterSection = itemView.findViewById(R.id.reporterSection);
            remarkSection = itemView.findViewById(R.id.remarkSection);
            
            // Owner information
            ownerName = itemView.findViewById(R.id.ownernametv);
            ownerNumber = itemView.findViewById(R.id.ownernumbertv);
            
            // Reporter information
            reporterName = itemView.findViewById(R.id.reporterNameTv);
            reporterEmail = itemView.findViewById(R.id.reporterEmailTv);
            
            // Remarks
            remark = itemView.findViewById(R.id.remarkTv);
            
            // Availability status
            availabilityStatus = itemView.findViewById(R.id.availabilityStatus);
        }
    }
}
