package com.myapp.singleton_factory;

public class MySQLConnection implements Connection {
    public void open() { System.out.println(">>> Đang kết nối tới MySQL..."); }
}