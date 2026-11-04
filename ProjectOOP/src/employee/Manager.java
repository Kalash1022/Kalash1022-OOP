package employee;

import java.time.LocalDate;

public class Manager extends Employee {
    private double bonus;

	@Override
	public double calSalary() {
		return baseSalary + bonus;
	}
	@Override
	public String display() {
		return "Manager Display: \n"+this.getID() +"\n"+ this.getName() +"\n"+  this.getPosition() +"\n"+ this.getStartDate()  +"\n"+ this.calSalary() +"\n";
	}
    public Manager(String name, String position, LocalDate startDate, double baseSalary, double bonus) {
		super(name,position,startDate,baseSalary);
		this.bonus=bonus;
		
	}

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
}