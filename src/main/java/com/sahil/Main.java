package com.sahil;

import java.sql.SQLOutput;
import java.util.Scanner;
import com.sahil.dao.UserDAO;
import com.sahil.model.User;

import com.sahil.dao.CategoryDAO;
import com.sahil.model.Category;

import com.sahil.dao.ExpenseDAO;
import com.sahil.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.ArrayList;
import com.sahil.dao.ExpenseDAO;
import com.sahil.model.Expense;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n====================================");
            System.out.println("      EXPENSE TRACKER SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add User");
            System.out.println("2. Add Category");
            System.out.println("3. Add Expense");
            System.out.println("4. View Expenses");
            System.out.println("5. Update Expense");
            System.out.println("6. Delete Expense");
            System.out.println("7. Search Expense By Category");
            System.out.println("8. Search Expense By User");
            System.out.println("9. Total Expense By User");
            System.out.println("10. Monthly Expense Report");
            System.out.println("11. Expense Summary");
            System.out.println("12. Exit");
            System.out.println("====================================");

            System.out.print("Enter Your Choice : ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice){
                case 1: {
                    scanner.nextLine();   // Buffer clear

                    User user = new User();
                    String name;

                    do{
                        System.out.print("Enter Name : ");
                        name  = scanner.nextLine();

                        if (name.trim().isEmpty()) {
                            System.out.println("Name cannot be empty!");
                        }
                    }
                    while (name.trim().isEmpty());

                    user.setName(name);



                    String email;
                    do{
                        System.out.print("Enter Email : ");
                        email = scanner.nextLine();

                        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                            System.out.println("Invalid Email!");
                        }
                    }while (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$"));

                    user.setEmail(email);



                    String password;

                    do {

                        System.out.print("Enter Password : ");
                        password = scanner.nextLine();

                        if (password.trim().isEmpty()) {
                            System.out.println("Password cannot be empty!");
                        } else if (password.length() < 6) {
                            System.out.println("Password must be at least 6 characters!");
                        }

                    } while (password.trim().isEmpty() || password.length() < 6);

                    user.setPassword(password);

                    UserDAO userDAO = new UserDAO();

                    boolean result = userDAO.addUser(user);

                    if (result) {
                        System.out.println("User Added Successfully!");
                    } else {
                        System.out.println("User Not Added!");
                    }

                    break;
                }

                case 2: {

                    scanner.nextLine();   // Buffer clear

                    Category category = new Category();

                    System.out.print("Enter Category Name : ");
                    category.setCategoryName(scanner.nextLine());

                    CategoryDAO categoryDAO = new CategoryDAO();

                    boolean categoryResult = categoryDAO.addCategory(category);

                    if (categoryResult) {
                        System.out.println("Category Added Successfully!");
                    } else {
                        System.out.println("Category Not Added!");
                    }

                    break;
                }

                case 3: {

                    scanner.nextLine();   // Buffer Clear

                    Expense expense = new Expense();

                    BigDecimal amount = null;

                    while (true) {

                        System.out.print("Enter Amount : ");
                        String input = scanner.nextLine();

                        if (input.trim().isEmpty()) {
                            System.out.println("Amount cannot be empty!");
                            continue;
                        }

                        try {

                            amount = new BigDecimal(input);

                            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                                System.out.println("Amount must be greater than 0!");
                                continue;
                            }

                            break;

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid amount!");

                        }
                    }

                    expense.setAmount(amount);

                    String description;

                    do {

                        System.out.print("Enter Description : ");
                        description = scanner.nextLine();

                        if (description.trim().isEmpty()) {
                            System.out.println("Description cannot be empty!");
                        }

                    } while (description.trim().isEmpty());

                    expense.setDescription(description);

                    LocalDate expenseDate;

                    while (true) {

                        System.out.print("Enter Expense Date (yyyy-mm-dd) : ");

                        try {

                            expenseDate = LocalDate.parse(scanner.nextLine());
                            if (expenseDate.isAfter(LocalDate.now())) {
                                System.out.println("Expense date cannot be in the future!");
                                continue;
                            }

                            break;

                        } catch (DateTimeParseException e) {

                            System.out.println("Invalid Date! Please use yyyy-mm-dd format.");

                        }
                    }

                    expense.setExpenseDate(expenseDate);

                    CategoryDAO categoryDAO = new CategoryDAO();

                    int categoryId;

                    while (true) {

                        System.out.print("Enter Category ID : ");
                        try {

                            categoryId = Integer.parseInt(scanner.nextLine());

                            if (categoryDAO.isCategoryExists(categoryId)) {
                                break;
                            } else {
                                System.out.println("Invalid Category ID! Please try again.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number!");
                        }

                    }

                    expense.setCategoryId(categoryId);

                    UserDAO userDAO = new UserDAO();
                    int userId;

                    while(true){
                        System.out.print("Enter User ID : ");

                        try{
                            userId= Integer.parseInt(scanner.nextLine());

                            if(userDAO.isUserExists(userId)){
                                break;
                            }
                            else{
                                System.out.println("Invalid User ID! Please try again.");
                            }
                        }catch (NumberFormatException e){
                            System.out.println("Please enter a valid number!");
                        }
                    }
                    expense.setUserId(userId);


                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    boolean expenseResult = expenseDAO.addExpense(expense);

                    if (expenseResult) {
                        System.out.println("Expense Added Successfully!");
                    } else {
                        System.out.println("Expense Not Added!");
                    }

                    break;
                }

                case 4: {

                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    ArrayList<Expense> expenseList = expenseDAO.getAllExpenses();

                    if (expenseList.isEmpty()) {
                        System.out.println("No Expenses Found!");
                    } else {

                        System.out.println("\n========== EXPENSE LIST ==========");

                        for (Expense exp : expenseList) {

                            System.out.println("ID : " + exp.getId());
                            System.out.println("Amount : " + exp.getAmount());
                            System.out.println("Description : " + exp.getDescription());
                            System.out.println("Date : " + exp.getExpenseDate());
                            System.out.println("Category : " + exp.getCategoryName());
                            System.out.println("User : " + exp.getUserName());

                            System.out.println("--------------------------------");
                        }
                    }

                    break;
                }
                case 5: {

                    scanner.nextLine(); // Buffer Clear

                    Expense expense = new Expense();

                    System.out.print("Enter Expense ID : ");
                    expense.setId(Integer.parseInt(scanner.nextLine()));

                    scanner.nextLine(); // Buffer Clear

                    System.out.print("Enter New Amount : ");
                    expense.setAmount(new BigDecimal(scanner.nextLine()));

                    System.out.print("Enter New Description : ");
                    expense.setDescription(scanner.nextLine());

                    System.out.print("Enter New Expense Date (yyyy-mm-dd) : ");
                    expense.setExpenseDate(LocalDate.parse(scanner.nextLine()));

                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    boolean result = expenseDAO.updateExpense(expense);

                    if (result) {
                        System.out.println("Expense Updated Successfully!");
                    } else {
                        System.out.println("Expense Not Found!");
                    }

                    break;
                }
                case 6: {

                    System.out.print("Enter Expense ID to Delete : ");

                    int expenseId = Integer.parseInt(scanner.nextLine());

                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    boolean result = expenseDAO.deleteExpense(expenseId);

                    if (result) {
                        System.out.println("Expense Deleted Successfully!");
                    } else {
                        System.out.println("Expense Not Found!");
                    }

                    break;
                }
                case 7: {

                    CategoryDAO categoryDAO = new CategoryDAO();
                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    int categoryId;

                    while (true) {

                        System.out.print("Enter Category ID : ");

                        try {

                            categoryId = Integer.parseInt(scanner.nextLine());

                            if (categoryDAO.isCategoryExists(categoryId)) {
                                break;
                            } else {
                                System.out.println("Invalid Category ID!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");

                        }

                    }
                    ArrayList<Expense> expenses = expenseDAO.getExpenseByCategory(categoryId);
                    System.out.println("Size = " + expenses.size());
                    for (Expense expense : expenses) {

                        System.out.println("ID : " + expense.getId());
                        System.out.println("Amount : " + expense.getAmount());
                        System.out.println("Description : " + expense.getDescription());
                        System.out.println("Date : " + expense.getExpenseDate());
                        System.out.println("Category ID : " + expense.getCategoryId());
                        System.out.println("User ID : " + expense.getUserId());

                        System.out.println("----------------------------");
                    }
                    break;
                }
                case 8: {

                    UserDAO userDAO = new UserDAO();
                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    int userId;

                    while (true) {

                        System.out.print("Enter User ID : ");

                        try {

                            userId = Integer.parseInt(scanner.nextLine());

                            if (userDAO.isUserExists(userId)) {
                                break;
                            } else {
                                System.out.println("Invalid User ID!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");

                        }
                    }
                    ArrayList<Expense> expenses = expenseDAO.getExpenseByUser(userId);

                    if (expenses.isEmpty()) {
                        System.out.println("No Expenses Found!");
                    } else {

                        for (Expense expense : expenses) {

                            System.out.println("ID : " + expense.getId());
                            System.out.println("Amount : " + expense.getAmount());
                            System.out.println("Description : " + expense.getDescription());
                            System.out.println("Date : " + expense.getExpenseDate());
                            System.out.println("Category ID : " + expense.getCategoryId());
                            System.out.println("User ID : " + expense.getUserId());

                            System.out.println("----------------------------");
                        }
                    }
                    break;

                }
                case 9: {

                    UserDAO userDAO = new UserDAO();
                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    int userId;

                    while (true) {

                        System.out.print("Enter User ID : ");

                        try {

                            userId = Integer.parseInt(scanner.nextLine());

                            if (userDAO.isUserExists(userId)) {
                                break;
                            } else {
                                System.out.println("Invalid User ID!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");

                        }
                    }
                    BigDecimal total = expenseDAO.getTotalExpenseByUser(userId);
                    System.out.println("Total Expense : " + total);
                    break;

                }

                case 10: {

                    UserDAO userDAO = new UserDAO();
                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    int userId;

                    while (true) {

                        System.out.print("Enter User ID : ");

                        try {

                            userId = Integer.parseInt(scanner.nextLine());

                            if (userDAO.isUserExists(userId)) {
                                break;
                            } else {
                                System.out.println("Invalid User ID!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");

                        }
                    }
                    int year;

                    while (true) {

                        System.out.print("Enter Year : ");

                        try {

                            year = Integer.parseInt(scanner.nextLine());

                            if (year >= 2000 && year <= 2100) {
                                break;
                            } else {
                                System.out.println("Please enter a valid year!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");
                        }
                    }
                    int month;

                    while (true) {

                        System.out.print("Enter Month (1-12) : ");

                        try {

                            month = Integer.parseInt(scanner.nextLine());

                            if (month >= 1 && month <= 12) {
                                break;
                            } else {
                                System.out.println("Please enter month between 1 and 12!");
                            }

                        } catch (NumberFormatException e) {

                            System.out.println("Please enter a valid number!");
                        }
                    }
                    BigDecimal total = expenseDAO.getMonthlyExpense(userId, year, month);
                    System.out.println("Monthly Expense : " + total);
                    break;

                }
                case 11: {

                    UserDAO userDAO = new UserDAO();
                    ExpenseDAO expenseDAO = new ExpenseDAO();

                    int userId;

                    while (true) {

                        System.out.print("Enter User ID : ");

                        try {

                            userId = Integer.parseInt(scanner.nextLine());

                            if (userDAO.isUserExists(userId)) {
                                break;
                            } else {
                                System.out.println("Invalid User ID!");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number!");
                        }
                    }

                    int count = expenseDAO.getExpenseCountByUser(userId);
                    BigDecimal total = expenseDAO.getTotalExpenseByUser(userId);

                    System.out.println("=============================");
                    System.out.println("       EXPENSE SUMMARY");
                    System.out.println("=============================");
                    System.out.println("Total Expenses : " + count);
                    System.out.println("Total Amount   : " + total);
                    System.out.println("=============================");

                    break;
                }


                case 12: {
                    System.out.println("Thank You For Using Expense Tracker!");
                    System.exit(0);
                    break;
                }

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}