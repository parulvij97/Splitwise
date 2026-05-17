package com.scaler.splitwise.strategies;

import com.scaler.splitwise.dtos.Transaction;
import com.scaler.splitwise.models.Expense;
import com.scaler.splitwise.models.ExpenseUser;
import com.scaler.splitwise.models.ExpenseUserType;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
public class MinMaxHeapSettleUpStrategy implements SettleUpStrategy {
    @Override
    public List<Transaction> settle(List<Expense> expenses) {
        /*for( Expense expense : expenses){
            List<ExpenseUser> expenseUsers = expense.getExpenseUsers();
            for(ExpenseUser expenseUser : expenseUsers){
                int extra_amount=0;
                if(expenseUser.getExpenseUserType()== ExpenseUserType.PAID)
                    extra_amount
            }
        }*/
        return List.of(); // this was written by default so to avoid errors we kept it as it is
    }
}
