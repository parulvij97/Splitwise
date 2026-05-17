package com.scaler.splitwise.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ExpenseUser extends BaseModel{
    @Enumerated(EnumType.ORDINAL)
    private ExpenseUserType expenseUserType;
    @ManyToOne
    private Expense expense;
    @ManyToOne
    private User user;
    private int amount; // ExpenseUser.amount → per-user contribution/liability like A:1000 paid/had to pay
}
//ExpenseUser class is a mapping class to replace who had to pay, who paid
