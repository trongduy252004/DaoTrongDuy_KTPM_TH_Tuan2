package com.myapp.singleton_factory;

public class ConnectionFactory {
    public static Connection getConnection(String type) {
        if (type.equalsIgnoreCase("mysql")) return new MySQLConnection();
        if (type.equalsIgnoreCase("postgre")) return new PostgreConnection();
        return null;
    }
}