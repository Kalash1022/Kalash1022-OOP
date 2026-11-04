package employee;

import java.time.*;
import java.util.*;
public class Employee {


	private int ID;
	private static int nbID;
	private String name;
	private String position;
	private LocalDate startDate;
	private Map<LocalDate,Boolean> absent;
	private double overtime;
	protected double baseSalary;
	public static final int MAX_ABSENT = 5;

	public double calSalary() {
		return baseSalary + (overtime * 100000); // ví dụ: 100.000 cho mỗi giờ OT
	}
	public void absentRequest() {}


	public String display() {
		return this.ID +"\n"+ this.name +"\n"+  this.position  +"\n"+ this.startDate  +"\n"+ this.baseSalary  +"\n";
	}
	public Employee(String name, String position, LocalDate startDate, double baseSalary) {
		super();
		this.nbID++;
		this.ID=this.nbID;
		this.name = name;
		this.position = position;
		this.startDate = startDate;
		this.baseSalary = baseSalary;
		this.overtime=0;
	}

	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public static int getNbID() {
		return nbID;
	}
	public static void setNbID(int nbID) {
		Employee.nbID = nbID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public double getOvertime() {
		return overtime;
	}
	public void setOvertime(double overtime) {
		this.overtime = overtime;
	}
	public double getBaseSalary() {
		return baseSalary;
	}
	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}
	public static int getMaxAbsent() {
		return MAX_ABSENT;
	}
	public Map<LocalDate, Boolean> getAbsent() {
		return absent;
	}
	public void setAbsent(Map<LocalDate, Boolean> absent) {
		this.absent =new LinkedHashMap<LocalDate,Boolean>(absent);
	}
}