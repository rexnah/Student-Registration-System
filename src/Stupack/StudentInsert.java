package Stupack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentInsert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter Roll Number: ");
		int roll = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Department: ");
		String dept = sc.nextLine();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dex", "root", "root");
			
			String  sql = "INSERT INTO students(name, roll, dept)VALUES(?, ?, ?)";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, name);
			ps.setInt(2, roll);
			ps.setString(3, dept);
			
			ps.executeUpdate();
			
			System.out.println("Students Inserted Successfully");
			
			ps.close();
			con.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();

	}

}
