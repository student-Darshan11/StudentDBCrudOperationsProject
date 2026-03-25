package newp;

import java.sql.*;
import java.util.Scanner;

public class StudentDBCrudOperations {

    public static void main(String[] args) throws Exception {

       
        Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jdbc", "root", "Darshan@123");

        Scanner sc = new Scanner(System.in);
        int operation;

        do {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Create");
            System.out.println("2. Retrieve");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            operation = sc.nextInt();
            sc.nextLine(); 

            switch (operation) {

                
                case 1:
                    System.out.print("Enter first name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Enter last name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine();

                    String insertSql = "INSERT INTO Students (firstName, lastName, age, Grade) VALUES (?, ?, ?, ?)";

                    try (PreparedStatement ps = connection.prepareStatement(insertSql)) {
                        ps.setString(1, firstName);
                        ps.setString(2, lastName);
                        ps.setInt(3, age);
                        ps.setString(4, grade);

                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Student Added!" : "Insert Failed!");
                    }
                    break;

                
                case 2:
                    String selectSql = "SELECT * FROM Students";

                    try (Statement st = connection.createStatement();
                         ResultSet rs = st.executeQuery(selectSql)) {

                        while (rs.next()) {
                            int id = rs.getInt("id");  
                            String fName = rs.getString("firstName");
                            String lName = rs.getString("lastName");
                            int sAge = rs.getInt("age");
                            String sGrade = rs.getString("Grade");

                            System.out.println("ID: " + id +
                                    ", Name: " + fName + " " + lName +
                                    ", Age: " + sAge +
                                    ", Grade: " + sGrade);
                        }
                    }
                    break;

               
                case 3:
                    System.out.print("Enter student ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("1. Update Name");
                    System.out.println("2. Update Age");
                    System.out.println("3. Update Grade");
                    System.out.print("Choose: ");
                    int choice = sc.nextInt();
                    sc.nextLine();

                    PreparedStatement ps = null;

                    switch (choice) {

                        case 1:
                            System.out.print("Enter new first name: ");
                            String newF = sc.nextLine();
                            System.out.print("Enter new last name: ");
                            String newL = sc.nextLine();

                            ps = connection.prepareStatement(
                                    "UPDATE Students SET firstName=?, lastName=? WHERE id=?");
                            ps.setString(1, newF);
                            ps.setString(2, newL);
                            ps.setInt(3, id);
                            break;

                        case 2:
                            System.out.print("Enter new age: ");
                            int newAge = sc.nextInt();

                            ps = connection.prepareStatement(
                                    "UPDATE Students SET age=? WHERE id=?");
                            ps.setInt(1, newAge);
                            ps.setInt(2, id);
                            break;

                        case 3:
                            System.out.print("Enter new grade: ");
                            String newGrade = sc.nextLine();

                            ps = connection.prepareStatement(
                                    "UPDATE Students SET Grade=? WHERE id=?");
                            ps.setString(1, newGrade);
                            ps.setInt(2, id);
                            break;

                        default:
                            System.out.println("Invalid choice!");
                            continue;
                    }

                    int updated = ps.executeUpdate();
                    System.out.println(updated > 0 ? "Updated Successfully!" : "Update Failed!");
                    ps.close();
                    break;

                
                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();

                    String deleteSql = "DELETE FROM Students WHERE id=?";

                    try (PreparedStatement psDel = connection.prepareStatement(deleteSql)) {
                        psDel.setInt(1, deleteId);
                        int deleted = psDel.executeUpdate();

                        System.out.println(deleted > 0 ? "Deleted Successfully!" : "Delete Failed!");
                    }
                    break;

                case 5:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (operation != 5);

        sc.close();
        connection.close();
    }
}