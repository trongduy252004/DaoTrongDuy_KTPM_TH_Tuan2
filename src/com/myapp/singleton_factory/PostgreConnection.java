package com.myapp.singleton_factory;

public class PostgreConnection implements Connection {
    public void open() { System.out.println(">>> Đang kết nối tới PostgreSQL..."); }
}