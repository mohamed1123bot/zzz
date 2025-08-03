package com.example.task2;

import java.sql.*;

public class DatabaseUtil
{
    private static final String URL="jdbc:postgresql://localhost:5432/demo";
    private static final String USERNAME="postgres";
    private static final String PASSWORD="zozo";

    static
    {
        try {
        Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e)
        {
            throw new RuntimeException("connection failed"+e);
        }

    }
public static Connection getconnection()throws SQLException
{
    return DriverManager.getConnection(URL,USERNAME,PASSWORD);
}

public static  void closeconn(Connection conn , Statement stmt, ResultSet rs)
{
   try {if (rs!=null)rs.close();  }catch (SQLException ignored){}
    try {if (stmt !=null)stmt.close();   }catch (SQLException ignored){}
    try {if (conn !=null)conn.close();   }catch (SQLException ignored){}
}

}
