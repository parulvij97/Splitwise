package com.scaler.splitwise.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel{

    private String description;
    private int amount;// total amount of that expense
    @ManyToOne
    private Group group;
    @Enumerated(EnumType.ORDINAL)
    private ExpenseType expenseType;
    @ManyToOne
    private User createdBy; // this is the user who created the expense
    @OneToMany(mappedBy = "expense")
    private List<ExpenseUser> expenseUsers;
}
