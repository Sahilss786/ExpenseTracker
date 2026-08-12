package com.sahil.dao;
import com.sahil.config.DBConnection;
import com.sahil.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public boolean addUser(User user) {

        Connection connection = DBConnection.getConnection();
        String sql = "INSERT INTO user(name, email, password ) values (?,?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, user.getName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPassword());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                return true;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }


        return false;



    }
    public boolean isUserExists(int id) {

        Connection connection = DBConnection.getConnection();

        String sql = "SELECT * FROM user WHERE id = ?";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();

            return resultSet.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}


