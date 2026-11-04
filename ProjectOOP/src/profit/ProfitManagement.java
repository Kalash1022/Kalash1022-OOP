package profit;

import java.time.LocalDate;
import expense.ExpenseManagement;
import order.OrderManagement;

public class ProfitManagement {
    public static double calculateTotalRevenue(LocalDate start, LocalDate end) {
        return OrderManagement.calculateTotalAmountByDateRange(start, end);
    }

    public static double calculateTotalCost(LocalDate start, LocalDate end) {
        return ExpenseManagement.calculateTotalExpense(start, end);
    }

    public static double calculateProfit(LocalDate start, LocalDate end) {
        return calculateTotalRevenue(start, end) - calculateTotalCost(start, end);
    }
}
