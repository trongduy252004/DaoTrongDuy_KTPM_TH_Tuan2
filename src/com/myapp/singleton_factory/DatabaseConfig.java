package com.myapp.singleton_factory;

public class DatabaseConfig {
    private static DatabaseConfig instance;
    private String connectionString = "jdbc:mysql://localhost:3306/sinhvien_db";

    private DatabaseConfig() {} // Ngăn tạo mới từ bên ngoài

    public static DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public String getConnectionString() { return connectionString; }
}