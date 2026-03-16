package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MArksheetSearch {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/carss", "root", "root");

		System.out.println("Connection Esteblished Succesfully: " + conn.getCatalog());

		Statement stmt = conn.createStatement();

		ResultSet rs = stmt.executeQuery("select * from marksheet");

		System.out.print("Id");

		System.out.print("\t" + "RollNo.");

		System.out.print("\t" + "Name");

		System.out.print("\t" + "phy");

		System.out.print("\t" + "chm");

		System.out.print("\t" + "maths");

		System.out.print("\t" + "total");

		System.out.println("\t" + "percentage");

		while (rs.next()) {
			System.out.print(rs.getInt(1));
			System.out.print("\t" + rs.getString(2));
			System.out.print("\t" + rs.getString(3));
			System.out.print("\t" + rs.getInt(4));
			System.out.print("\t" + rs.getInt(5));
			System.out.print("\t" + rs.getInt(6));
			int total = rs.getInt(4) + rs.getInt(5) + rs.getInt(6);

			System.out.print("\t" + total);

			double percentage = total / 3;

			System.out.println("\t" + percentage);

		}
	}

}
