package com.sahil.dao;

import com.sahil.config.DBConnection;
import com.sahil.model.Category;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CategoryDAO {

    public boolean addCategory(Category category){

        Connection connection = DBConnection.getConnection();

        String sql = "INSERT INTO categories(category_name) VALUES(?)";

        try{

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1,category.getCategoryName());

            int rowAffected = statement.executeUpdate();

            if(rowAffected>0){
                return true;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }

        return false;
    }

    public ArrayList<Category> getAllCategories() {
        Connection connection = DBConnection.getConnection();

        ArrayList<Category> categoryList = new ArrayList<>();

        String sql = "SELECT * FROM categories";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            while(resultSet.next()){

                Category category = new Category();
                category.setId(resultSet.getInt("id"));
                category.setCategoryName(resultSet.getString("category_name"));
                categoryList.add(category);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categoryList;

    }
    public boolean isCategoryExists(int id) {

        Connection connection = DBConnection.getConnection();

        String sql = "SELECT * FROM categories WHERE id = ?";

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
