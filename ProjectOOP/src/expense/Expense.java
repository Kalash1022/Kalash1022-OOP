package expense;

import java.time.*;
public class Expense {

	private int ID;
    private static int nbID;
	private String expenseType;
    private LocalDate paidDate;
    private double total;
    
    public Expense(String expenseType, LocalDate paidDate, double total) {
		super();
		this.nbID++;
		this.ID=this.nbID;
		this.expenseType = expenseType;
		this.paidDate = paidDate;
		this.total = total;
	}
    public String display() {
    	return this.getID()+"\n"+ this.getExpenseType()+"\n"+this.getTotal()+"\n"+this.getPaidDate()+"\n";
    }
	public String getExpenseType() {
		return expenseType;
	}
	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}
	public LocalDate getPaidDate() {
		return paidDate;
	}
	public void setPaidDate(LocalDate paidDate) {
		this.paidDate = paidDate;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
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
		Expense.nbID = nbID;
	}
}