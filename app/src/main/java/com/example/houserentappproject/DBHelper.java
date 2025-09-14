package com.example.houserentappproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    // Database and table details
    private static final String DATABASE_NAME = "rentproject.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_USER = "user";
    private static final String TABLE_RENTAL_DETAILS = "rental_details";
    private static final String TABLE_CITIES = "cities";

    // Column names for user table
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_USER_TYPE = "user_type"; // "admin" or "user"
    private static final String COLUMN_CREATED_AT = "created_at";

    // Columns for the rental details table
    private static final String COLUMN_REFERENCE_NUMBER = "reference_number";
    private static final String COLUMN_PROPERTY_TYPE = "property_type";
    private static final String COLUMN_BEDROOMS = "bedrooms";
    private static final String COLUMN_DATE_TIME = "date_time";
    private static final String COLUMN_RENT_PRICE = "rent_price";
    private static final String COLUMN_FURNITURE_TYPE = "furniture_type";
    private static final String COLUMN_REMARK = "remark";
    private static final String COLUMN_REPORTER_NAME = "reporter_name";
    private static final String COLUMN_REPORTER_EMAIL = "reporter_email";
    private static final String COLUMN_CITY = "city";
    private static final String COLUMN_ADDRESS = "address";
    private static final String COLUMN_OWNER_NAME = "owner_name";
    private static final String COLUMN_OWNER_PHONE = "owner_phone";
    private static final String COLUMN_IS_AVAILABLE = "is_available";
    private static final String COLUMN_USER_ID = "user_id";

    // Columns for cities table
    private static final String COLUMN_CITY_ID = "city_id";
    private static final String COLUMN_CITY_NAME = "city_name";
    private static final String COLUMN_CITY_STATE = "city_state";

    // Constructor
    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Called when the database is first created
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create user table SQL query
        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_USER + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NAME + " TEXT NOT NULL, "
                + COLUMN_EMAIL + " TEXT UNIQUE NOT NULL, "
                + COLUMN_PASSWORD + " TEXT NOT NULL, "
                + COLUMN_PHONE + " TEXT, "
                + COLUMN_USER_TYPE + " TEXT DEFAULT 'user', "
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_USER_TABLE);

        // SQL query to create the rental details table
        String CREATE_RENTAL_TABLE = "CREATE TABLE " + TABLE_RENTAL_DETAILS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_REFERENCE_NUMBER + " TEXT UNIQUE NOT NULL, "
                + COLUMN_PROPERTY_TYPE + " TEXT NOT NULL, "
                + COLUMN_BEDROOMS + " TEXT NOT NULL, "
                + COLUMN_DATE_TIME + " DATETIME DEFAULT CURRENT_TIMESTAMP, "
                + COLUMN_RENT_PRICE + " REAL NOT NULL, "
                + COLUMN_FURNITURE_TYPE + " TEXT, "
                + COLUMN_REMARK + " TEXT, "
                + COLUMN_REPORTER_NAME + " TEXT, "
                + COLUMN_REPORTER_EMAIL + " TEXT, "
                + COLUMN_CITY + " TEXT NOT NULL, "
                + COLUMN_ADDRESS + " TEXT, "
                + COLUMN_OWNER_NAME + " TEXT NOT NULL, "
                + COLUMN_OWNER_PHONE + " TEXT, "
                + COLUMN_IS_AVAILABLE + " INTEGER DEFAULT 1, "
                + COLUMN_USER_ID + " INTEGER, "
                + "FOREIGN KEY(" + COLUMN_USER_ID + ") REFERENCES " + TABLE_USER + "(" + COLUMN_ID + ")" + ")";
        db.execSQL(CREATE_RENTAL_TABLE);

        // Create cities table
        String CREATE_CITIES_TABLE = "CREATE TABLE " + TABLE_CITIES + "("
                + COLUMN_CITY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_CITY_NAME + " TEXT UNIQUE NOT NULL, "
                + COLUMN_CITY_STATE + " TEXT" + ")";
        db.execSQL(CREATE_CITIES_TABLE);

        // Insert default cities
        insertDefaultCities(db);
    }

    // Called when the database is upgraded
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Add new columns to existing tables
            try {
                db.execSQL("ALTER TABLE " + TABLE_USER + " ADD COLUMN " + COLUMN_PHONE + " TEXT");
                db.execSQL("ALTER TABLE " + TABLE_USER + " ADD COLUMN " + COLUMN_USER_TYPE + " TEXT DEFAULT 'user'");
                db.execSQL("ALTER TABLE " + TABLE_USER + " ADD COLUMN " + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP");
                
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_CITY + " TEXT");
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_ADDRESS + " TEXT");
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_OWNER_NAME + " TEXT");
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_OWNER_PHONE + " TEXT");
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_IS_AVAILABLE + " INTEGER DEFAULT 1");
                db.execSQL("ALTER TABLE " + TABLE_RENTAL_DETAILS + " ADD COLUMN " + COLUMN_USER_ID + " INTEGER");
                
                // Create cities table
                String CREATE_CITIES_TABLE = "CREATE TABLE " + TABLE_CITIES + "("
                        + COLUMN_CITY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COLUMN_CITY_NAME + " TEXT UNIQUE NOT NULL, "
                        + COLUMN_CITY_STATE + " TEXT" + ")";
                db.execSQL(CREATE_CITIES_TABLE);
                
                // Insert default cities
                insertDefaultCities(db);
            } catch (Exception e) {
                // If alter table fails, recreate tables
                db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
                db.execSQL("DROP TABLE IF EXISTS " + TABLE_RENTAL_DETAILS);
                db.execSQL("DROP TABLE IF EXISTS " + TABLE_CITIES);
                onCreate(db);
            }
        }
    }

    // Insert default cities
    private void insertDefaultCities(SQLiteDatabase db) {
        String[] cities = {
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('Tamwe', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('Yankin', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('SanChaung', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('HlaeDan', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('Thamine', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('HlaingTharYar', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('SouthOakklapa', 'Yangon')",
            "INSERT INTO " + TABLE_CITIES + " (" + COLUMN_CITY_NAME + ", " + COLUMN_CITY_STATE + ") VALUES ('NorthOakklapa', 'Yangon')"
        };
        
        for (String city : cities) {
            try {
                db.execSQL(city);
            } catch (Exception e) {
                // City might already exist, ignore
            }
        }
    }

    // Register a new user (Insert user data into the user table)
    public boolean registerUser(String name, String email, String password, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME, name);
        contentValues.put(COLUMN_EMAIL, email);
        contentValues.put(COLUMN_PASSWORD, password);
        contentValues.put(COLUMN_PHONE, phone);
        contentValues.put(COLUMN_USER_TYPE, "user");

        // Insert into database
        long result = db.insert(TABLE_USER, null, contentValues);
        db.close();

        // If result is -1, there was an error, otherwise successful
        return result != -1;
    }

    // Register admin user
    public boolean registerAdmin(String name, String email, String password, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_NAME, name);
        contentValues.put(COLUMN_EMAIL, email);
        contentValues.put(COLUMN_PASSWORD, password);
        contentValues.put(COLUMN_PHONE, phone);
        contentValues.put(COLUMN_USER_TYPE, "admin");

        // Insert into database
        long result = db.insert(TABLE_USER, null, contentValues);
        db.close();

        // If result is -1, there was an error, otherwise successful
        return result != -1;
    }

    // Check if email already exists (for registration)
    public boolean checkUserEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER,
                new String[]{COLUMN_ID},
                COLUMN_EMAIL + " = ?",
                new String[]{email},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    // Validate user login by checking email and password
    public boolean validateLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER,
                new String[]{COLUMN_ID},
                COLUMN_EMAIL + " = ? AND " + COLUMN_PASSWORD + " = ?",
                new String[]{email, password},
                null, null, null);

        boolean valid = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return valid;
    }

    // Get user type (admin or user)
    public String getUserType(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER,
                new String[]{COLUMN_USER_TYPE},
                COLUMN_EMAIL + " = ?",
                new String[]{email},
                null, null, null);
        
        String userType = "user"; // default
        if (cursor != null && cursor.moveToFirst()) {
            userType = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_TYPE));
            cursor.close();
        }
        db.close();
        return userType;
    }

    // Get user ID by email
    public int getUserId(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER,
                new String[]{COLUMN_ID},
                COLUMN_EMAIL + " = ?",
                new String[]{email},
                null, null, null);
        
        int userId = -1;
        if (cursor != null && cursor.moveToFirst()) {
            userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
            cursor.close();
        }
        db.close();
        return userId;
    }

    public String getUserName(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER, 
                new String[]{COLUMN_NAME}, 
                COLUMN_EMAIL + " = ?",
                new String[]{email}, 
                null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            String userName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
            cursor.close();
            db.close();
            return userName;
        }
        cursor.close();
        db.close();
        return null;
    }

    // Get all rentals
    public Cursor getAllRentals() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS, null, null, null, null, null, COLUMN_DATE_TIME + " DESC");
    }

    // Get rentals by city
    public Cursor getRentalsByCity(String city) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_CITY + " = ? AND " + COLUMN_IS_AVAILABLE + " = 1",
                new String[]{city},
                null, null, COLUMN_RENT_PRICE + " ASC");
    }

    // Get available rentals
    public Cursor getAvailableRentals() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_IS_AVAILABLE + " = 1",
                null,
                null, null, COLUMN_DATE_TIME + " DESC");
    }

    // Get rentals by user
    public Cursor getRentalsByUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_USER_ID + " = ?",
                new String[]{String.valueOf(userId)},
                null, null, COLUMN_DATE_TIME + " DESC");
    }

    // Method to insert rental details
    public boolean addRental(String referenceNumber, String propertyType, String bedrooms, 
                           String dateTime, double rentPrice, String furnitureType, String remark, 
                           String reporterName, String reporterEmail, String city, String address,
                           String ownerName, String ownerPhone, int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_REFERENCE_NUMBER, referenceNumber);
        values.put(COLUMN_PROPERTY_TYPE, propertyType);
        values.put(COLUMN_BEDROOMS, bedrooms);
        values.put(COLUMN_DATE_TIME, dateTime);
        values.put(COLUMN_RENT_PRICE, rentPrice);
        values.put(COLUMN_FURNITURE_TYPE, furnitureType);
        values.put(COLUMN_REMARK, remark);
        values.put(COLUMN_REPORTER_NAME, reporterName);
        values.put(COLUMN_REPORTER_EMAIL, reporterEmail);
        values.put(COLUMN_CITY, city);
        values.put(COLUMN_ADDRESS, address);
        values.put(COLUMN_OWNER_NAME, ownerName);
        values.put(COLUMN_OWNER_PHONE, ownerPhone);
        values.put(COLUMN_USER_ID, userId);
        values.put(COLUMN_IS_AVAILABLE, 1);

        // Insert the row in the table, returning -1 if there's an error
        long result = db.insert(TABLE_RENTAL_DETAILS, null, values);
        db.close();

        // Return true if inserted successfully, otherwise false
        return result != -1;
    }

    // Method to retrieve rental details by reference number
    public Cursor getRentalByReferenceNumber(String referenceNumber) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_REFERENCE_NUMBER + " = ?",
                new String[]{referenceNumber},
                null, null, null);
        return cursor;
    }

    // Method to update rental details by ID
    public boolean updateRental(int id, String referenceNumber, String propertyType, String bedrooms, 
                               String dateTime, double rentPrice, String furnitureType, String remark, 
                               String reporterName, String reporterEmail, String city, String address,
                               String ownerName, String ownerPhone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_REFERENCE_NUMBER, referenceNumber);
        values.put(COLUMN_PROPERTY_TYPE, propertyType);
        values.put(COLUMN_BEDROOMS, bedrooms);
        values.put(COLUMN_DATE_TIME, dateTime);
        values.put(COLUMN_RENT_PRICE, rentPrice);
        values.put(COLUMN_FURNITURE_TYPE, furnitureType);
        values.put(COLUMN_REMARK, remark);
        values.put(COLUMN_REPORTER_NAME, reporterName);
        values.put(COLUMN_REPORTER_EMAIL, reporterEmail);
        values.put(COLUMN_CITY, city);
        values.put(COLUMN_ADDRESS, address);
        values.put(COLUMN_OWNER_NAME, ownerName);
        values.put(COLUMN_OWNER_PHONE, ownerPhone);

        int rowsAffected = db.update(TABLE_RENTAL_DETAILS, values,
                COLUMN_ID + " = ?",
                new String[]{Integer.toString(id)});
        db.close();

        // Return true if at least one row was updated, otherwise false
        return rowsAffected > 0;
    }

    // Method to mark rental as unavailable
    public boolean markRentalUnavailable(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_AVAILABLE, 0);

        int rowsAffected = db.update(TABLE_RENTAL_DETAILS, values,
                COLUMN_ID + " = ?",
                new String[]{Integer.toString(id)});
        db.close();

        return rowsAffected > 0;
    }

    // Method to mark rental as available
    public boolean markRentalAvailable(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_AVAILABLE, 1);

        int rowsAffected = db.update(TABLE_RENTAL_DETAILS, values,
                COLUMN_ID + " = ?",
                new String[]{Integer.toString(id)});
        db.close();

        return rowsAffected > 0;
    }

    // Method to delete rental details by ID
    public boolean deleteRental(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_RENTAL_DETAILS,
                COLUMN_ID + " = ?",
                new String[]{Integer.toString(id)});
        db.close();

        // Return true if at least one row was deleted, otherwise false
        return rowsDeleted > 0;
    }

    // Get all cities
    public Cursor getAllCities() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_CITIES, null, null, null, null, null, COLUMN_CITY_NAME + " ASC");
    }

    // Add new city
    public boolean addCity(String cityName, String cityState) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CITY_NAME, cityName);
        values.put(COLUMN_CITY_STATE, cityState);

        long result = db.insert(TABLE_CITIES, null, values);
        db.close();

        return result != -1;
    }

    // Search rentals by price range
    public Cursor searchRentalsByPrice(double minPrice, double maxPrice) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_RENT_PRICE + " BETWEEN ? AND ? AND " + COLUMN_IS_AVAILABLE + " = 1",
                new String[]{String.valueOf(minPrice), String.valueOf(maxPrice)},
                null, null, COLUMN_RENT_PRICE + " ASC");
    }

    // Search rentals by property type
    public Cursor searchRentalsByType(String propertyType) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_RENTAL_DETAILS,
                null,
                COLUMN_PROPERTY_TYPE + " = ? AND " + COLUMN_IS_AVAILABLE + " = 1",
                new String[]{propertyType},
                null, null, COLUMN_RENT_PRICE + " ASC");
    }

    // Get rental statistics
    public Cursor getRentalStatistics() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_CITY + ", COUNT(*) as count, AVG(" + COLUMN_RENT_PRICE + ") as avg_price " +
                      "FROM " + TABLE_RENTAL_DETAILS + " " +
                      "WHERE " + COLUMN_IS_AVAILABLE + " = 1 " +
                      "GROUP BY " + COLUMN_CITY + " " +
                      "ORDER BY count DESC";
        return db.rawQuery(query, null);
    }
}
