package com.codegnan.javaapp05032026.entity;

import java.util.Objects;

public class Employee  {
	private int employeeID;
	private String firstName;
	private String LastName;
	private String dateOfJoining;
	private String emailAddress;
	private String mobileNumber;
	
	public Employee() {
	
	}

	public Employee(int employeeID, String firstName, String lastName, String dateOfJoining, String emailAddress,
			String mobileNumber) {
		this.employeeID = employeeID;
		this.firstName = firstName;
		LastName = lastName;
		this.dateOfJoining = dateOfJoining;
		this.emailAddress = emailAddress;
		this.mobileNumber = mobileNumber;
	}

	public int getEmployeeID() {
		return employeeID;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return LastName;
	}

	public String getDateOfJoining() {
		return dateOfJoining;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public void setDateOfJoining(String dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	@Override
	public String toString() {
		return "Employee [employeeID=" + employeeID + ", firstName=" + firstName + ", LastName=" + LastName
				+ ", dateOfJoining=" + dateOfJoining + ", emailAddress=" + emailAddress + ", mobileNumber="
				+ mobileNumber + "]";
	}

	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(LastName, other.LastName) && Objects.equals(dateOfJoining, other.dateOfJoining)
				&& Objects.equals(emailAddress, other.emailAddress) && employeeID == other.employeeID
				&& Objects.equals(firstName, other.firstName) && Objects.equals(mobileNumber, other.mobileNumber);
	}
	
	
	
	
	
}
