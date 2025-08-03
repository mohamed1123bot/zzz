package com.example.task2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDao
{
    public void addnewuser(User user)  {
        String sql="INSERT INTO users (firstname,lastname,username,password,email,phonenumber)VALUES (?,?,?,?,?,?)";
        try(Connection conn= DatabaseUtil.getconnection(); PreparedStatement stmt=conn.prepareStatement(sql))
        {
            stmt.setString(1,user.getFirstname());
            stmt.setString(2,user.getLastname());
            stmt.setString(3,user.getUsername());
            stmt.setString(4,user.getPassword());
            stmt.setString(5,user.getEmail());
            stmt.setString(6,user.getPhonenumber());
            stmt.executeUpdate();


        }
        catch (SQLException e)
        {
            throw new RuntimeException("failed to add user"+e);
        }
    }
    public User getbyid(int id) throws SQLException
    {
        String sql="SELECT * FROM users WHERE id= ? AND isdeleted=FALSE";
        try (Connection conn =DatabaseUtil.getconnection();PreparedStatement stmt =conn.prepareStatement(sql))
        {
             stmt.setInt(1,id);
            ResultSet rs=stmt.executeQuery();
            if (rs.next()) return mapUser(rs);
        }
        catch (SQLException e)
        {
            throw new RuntimeException("failed to find user "+e);
        }
        return null;
    }

    private User mapUser(ResultSet rs)
    {
        try {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setFirstname(rs.getString("firstname"));
            user.setEmail(rs.getString("email"));
            user.setIsdeleted(rs.getBoolean("isdeleted"));
            user.setPassword(rs.getString("password"));
            // ضيف أي أعمدة تانية موجودة في جدول users
            return user;
        } catch (SQLException e) {
            throw new RuntimeException("Error mapping user: " + e.getMessage(), e);
        }
    }

         public void Updateuser(User user )throws SQLException
         {
             String sql="UPDATE users SET firstname=?,lastname=?,username=?,password=?,email=?,phonenumber=?WHERE id=? ";
             try (Connection conn =DatabaseUtil.getconnection();PreparedStatement stmt =conn.prepareStatement(sql))
             {
                 stmt.setString(1,user.getFirstname());
                 stmt.setString(2,user.getLastname());
                 stmt.setString(3, user.getUsername());
                 stmt.setString(6,user.getPhonenumber());
         stmt.setString(4,user.getPassword());
         stmt.setString(5,user.getEmail());
         stmt.setInt(7, user.getId());
         stmt.executeUpdate();
     }
     catch (SQLException e)
     {
         throw new RuntimeException("failed to update user"+e);
     }
    }

    public User getbyusername(String username)throws SQLException
    {
        String sql="SELECT * FROM users WHERE username= ? AND isdeleted=FALSE";
        try (Connection conn = DatabaseUtil.getconnection(); PreparedStatement stmt =conn.prepareStatement(sql) )
        {
           stmt.setString(1,username);
           ResultSet rs=stmt.executeQuery();

           if (rs.next())return mapUser(rs);
        }
        catch (SQLException e)
        {
            throw new RuntimeException("failed to get user "+e);
        }
        return null;
    }

    public void deleteuserbyid(int id)throws SQLException
    {
        String sql="UPDATE users SET isdeleted=TRUE WHERE id=?";
        try (Connection conn = DatabaseUtil.getconnection(); PreparedStatement stmt =conn.prepareStatement(sql))
        {
            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException("failed to delete user"+e);
        }

    }
    public List<User> getAllUsers()throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE isdeleted=FALSE";
        try (Connection conn = DatabaseUtil.getconnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next())
            {
                users.add(mapUser(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("failed to get all users" + e);
        }

      return users;
    }
    public User login(String username, String Password) throws SQLException
    {
        User user = getbyusername(username);

        if (user == null)
        {
            throw new RuntimeException("User not found");
        }

        if (user.getPassword() == null || !user.getPassword().equals(Password)) {
            throw new RuntimeException("Incorrect password");
        }

        return user;
    }

}
