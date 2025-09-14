package com.example.houserentappproject;

public class House {
    private int id;
    private String referenceNumber;
    private String propertyType;
    private String bedrooms;
    private String dateTime;
    private double rentPrice;
    private String furnitureType;
    private String remark;
    private String reporterName;
    private String reporterEmail;
    private String city;
    private String address;
    private String ownerName;
    private String ownerPhone;
    private boolean isAvailable;
    private int userId;

    // Default constructor
    public House() {
    }

    // Constructor with all parameters
    public House(int id, String referenceNumber, String propertyType, String bedrooms, 
                String dateTime, double rentPrice, String furnitureType, String remark,
                String reporterName, String reporterEmail, String city, String address,
                String ownerName, String ownerPhone, boolean isAvailable, int userId) {
        this.id = id;
        this.referenceNumber = referenceNumber;
        this.propertyType = propertyType;
        this.bedrooms = bedrooms;
        this.dateTime = dateTime;
        this.rentPrice = rentPrice;
        this.furnitureType = furnitureType;
        this.remark = remark;
        this.reporterName = reporterName;
        this.reporterEmail = reporterEmail;
        this.city = city;
        this.address = address;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.isAvailable = isAvailable;
        this.userId = userId;
    }

    // Constructor for backward compatibility
    public House(String ownerName, String ownerPhone, String propertyType, String rentPrice, String city) {
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.propertyType = propertyType;
        this.rentPrice = Double.parseDouble(rentPrice);
        this.city = city;
        this.isAvailable = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public String getBedrooms() {
        return bedrooms;
    }

    public String getDateTime() {
        return dateTime;
    }

    public double getRentPrice() {
        return rentPrice;
    }

    public String getFurnitureType() {
        return furnitureType;
    }

    public String getRemark() {
        return remark;
    }

    public String getReporterName() {
        return reporterName;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getUserId() {
        return userId;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public void setBedrooms(String bedrooms) {
        this.bedrooms = bedrooms;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public void setRentPrice(double rentPrice) {
        this.rentPrice = rentPrice;
    }

    public void setFurnitureType(String furnitureType) {
        this.furnitureType = furnitureType;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public void setReporterEmail(String reporterEmail) {
        this.reporterEmail = reporterEmail;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Legacy getters for backward compatibility
    public String getName() {
        return ownerName;
    }

    public String getNumber() {
        return ownerPhone;
    }

    public String getType() {
        return propertyType;
    }

    public String getRent() {
        return String.valueOf(rentPrice);
    }

    @Override
    public String toString() {
        return "House{" +
                "id=" + id +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", propertyType='" + propertyType + '\'' +
                ", bedrooms='" + bedrooms + '\'' +
                ", rentPrice=" + rentPrice +
                ", city='" + city + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
