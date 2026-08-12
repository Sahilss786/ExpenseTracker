package com.sahil.dao;
import com.sahil.config.DBConnection;
import com.sahil.model.Expense;

import javax.xml.transform.Result;
import java.math.BigDecimal;
import java.sql.*;

import java.util.ArrayList;

public class ExpenseDAO {

    public boolean addExpense(Expense expense){

        Connection connection = DBConnection.getConnection();

        String sql = "INSERT INTO expenses(amount, description, expense_date, category_id, user_id) values(?,?,?,?,?)";

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setBigDecimal(1,expense.getAmount());
            statement.setString(2, expense.getDescription());
            statement.setDate(3, java.sql.Date.valueOf(expense.getExpenseDate()));
            statement.setInt(4,expense.getCategoryId());
            statement.setInt(5,expense.getUserId());

            int rowAffected = statement.executeUpdate();

            if(rowAffected>0){
                return true;
            }

        }catch (SQLException e ){
            e.printStackTrace();
        }

        return false;

    }

    public ArrayList<Expense> getAllExpenses(){

        Connection connection = DBConnection.getConnection();

        ArrayList<Expense> expenseList = new ArrayList<>();
        String sql =
                "SELECT e.id, e.amount, e.description, e.expense_date, " +
                        "c.category_name, u.name " +
                        "FROM expenses e " +
                        "JOIN categories c ON e.category_id = c.id " +
                        "JOIN user u ON e.user_id = u.id";
         try{

             PreparedStatement statement = connection.prepareStatement(sql);

             ResultSet resultSet = statement.executeQuery();

             while(resultSet.next()){

                 Expense expense = new Expense();

                 expense.setId(resultSet.getInt("id"));
                 expense.setAmount(resultSet.getBigDecimal("amount"));
                 expense.setDescription(resultSet.getString("description"));
                 expense.setExpenseDate(resultSet.getDate("expense_date").toLocalDate());

                 expense.setCategoryName(resultSet.getString("category_name"));
                 expense.setUserName(resultSet.getString("name"));

                 expenseList.add(expense);
             }

         }catch (SQLException e){
             e.printStackTrace();
         }
         return expenseList;
    }
    public boolean updateExpense(Expense expense) {

        Connection connection = DBConnection.getConnection();

        String sql = "UPDATE expenses SET amount = ?, description = ?, expense_date = ? WHERE id = ?";

        try {
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setBigDecimal(1, expense.getAmount());
            statement.setString(2, expense.getDescription());
            statement.setDate(3, java.sql.Date.valueOf(expense.getExpenseDate()));
            statement.setInt(4, expense.getId());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteExpense(int id){
        Connection connection = DBConnection.getConnection();

        String sql  = "DELETE FROM expenses WHERE id=?";

        try{
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,id);

            int rowAffected = statement.executeUpdate();

            if(rowAffected>0){
                return true;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<Expense> getExpenseByCategory(int categoryId) {

        Connection connection = DBConnection.getConnection();
        ArrayList<Expense> expenses = new ArrayList<>();

        String sql = "SELECT * FROM expenses WHERE category_id = ?";

        try{

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, categoryId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {

                Expense expense = new Expense();

                expense.setId(resultSet.getInt("id"));
                expense.setAmount(resultSet.getBigDecimal("amount"));
                expense.setDescription(resultSet.getString("description"));
                expense.setExpenseDate(resultSet.getDate("expense_date").toLocalDate());
                expense.setCategoryId(resultSet.getInt("category_id"));
                expense.setUserId(resultSet.getInt("user_id"));

                expenses.add(expense);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return expenses;


    }
    public ArrayList<Expense> getExpenseByUser(int userId){
        Connection connection = DBConnection.getConnection();

        ArrayList<Expense> expenses = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE user_id = ?";

        try{
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1,userId);
            ResultSet resultSet = statement.executeQuery();


            while(resultSet.next()){
                Expense expense = new Expense();

                expense.setId(resultSet.getInt("id"));
                expense.setAmount(resultSet.getBigDecimal("amount"));
                expense.setDescription(resultSet.getString("description"));
                expense.setExpenseDate(resultSet.getDate("expense_date").toLocalDate());
                expense.setCategoryId(resultSet.getInt("category_id"));
                expense.setUserId(resultSet.getInt("user_id"));

                expenses.add(expense);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return expenses;
    }

    public BigDecimal getTotalExpenseByUser(int userId) {
        Connection connection = DBConnection.getConnection();

        String sql = "SELECT SUM(amount) FROM expenses WHERE user_id = ?";
        BigDecimal total = BigDecimal.ZERO;
        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, userId);
            ResultSet resultSet = statement.executeQuery();


            if (resultSet.next()) {
                total = resultSet.getBigDecimal(1);
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return total;

    }
    public BigDecimal getMonthlyExpense(int userId, int year, int month) {
        Connection connection = DBConnection.getConnection();
        String sql = "SELECT SUM(amount) FROM expenses WHERE user_id = ? AND YEAR(expense_date) = ? AND MONTH(expense_date) = ?";

        BigDecimal total = BigDecimal.ZERO;
        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, userId);
            statement.setInt(2, year);
            statement.setInt(3, month);

            ResultSet resultSet = statement.executeQuery();



            if (resultSet.next()) {
                total = resultSet.getBigDecimal(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    return total;
    }
    public int getExpenseCountByUser(int userId) {

        Connection connection = DBConnection.getConnection();

        String sql = "SELECT COUNT(*) FROM expenses WHERE user_id = ?";

        int count = 0;

        try {

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, userId);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }
}