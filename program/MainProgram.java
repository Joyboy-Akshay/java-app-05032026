package com.codegnan.javaapp05032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.TreeSet;

import com.codegnan.javaapp05032026.entity.Employee;

public class MainProgram {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbResultSet = null;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn=DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050","root","root@123");
			dbStmt=dbConn.createStatement();
			
			String sql = "SELECT * FROM employee_information";
			dbResultSet = dbStmt.executeQuery(sql);
			
			ArrayList<Employee> list = new ArrayList<Employee>();
			
			LinkedHashSet<Employee> list2 = new LinkedHashSet<Employee>();
			
			HashSet<Employee> list3 = new HashSet<Employee>();
			
			//TreeSet<Employee> list4 = new TreeSet<Employee>();
			
			
			while(dbResultSet.next()) {
				
				Employee employee=new Employee();
				employee.setEmployeeID(dbResultSet.getInt("employee_id"));
				employee.setFirstName(dbResultSet.getString("first_name"));
				employee.setLastName(dbResultSet.getString("last_name"));
				employee.setDateOfJoining(dbResultSet.getString("date_of_joining"));
				employee.setEmailAddress(dbResultSet.getString("email_address"));
				employee.setMobileNumber(dbResultSet.getString("mobile_number"));
				
				list.add(employee);
				
			}
			
			Iterator<Employee> iterator= list.iterator();
			
			while(iterator.hasNext()) {
				System.out.println(iterator.next());
			}
			/*for(Employee employee:list) {
				System.out.println(employee);
			}*/
			
		}catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
			
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
			
		}finally {
			try {
				if(dbResultSet!=null) {
					dbResultSet.close();
						
				}
				
				if(dbStmt!=null) {
					dbStmt.close();
						
				}
				
				if(dbConn!=null) {
					dbConn.close();
				}
			}catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
		}
	}
}