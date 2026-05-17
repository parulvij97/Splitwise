package com.scaler.splitwise.services;

import com.scaler.splitwise.dtos.Transaction;
import com.scaler.splitwise.models.Expense;
import com.scaler.splitwise.models.ExpenseUser;
import com.scaler.splitwise.models.Group;
import com.scaler.splitwise.models.User;
import com.scaler.splitwise.repositories.ExpenseRepository;
import com.scaler.splitwise.repositories.ExpenseUserRepository;
import com.scaler.splitwise.repositories.GroupRepository;
import com.scaler.splitwise.repositories.UserRepository;
import com.scaler.splitwise.strategies.SettleUpStrategy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SettleUpService { // we have to add qualifier because if we have 2 strategies then we need to tell
    // which strategy we need here so in the strategy class we used annotation can use this as well @Service also
    // sir said we can add @Component annotation also here
    private SettleUpStrategy settleUpStrategy;
    private UserRepository userRepository;
    private ExpenseUserRepository expenseUserRepository;
    private GroupRepository groupRepository;
    private ExpenseRepository expenseRepository;
    public SettleUpService(SettleUpStrategy settleUpStrategy, UserRepository userRepository, ExpenseUserRepository expenseUserRepository, GroupRepository groupRepository, ExpenseRepository expenseRepository) {
        this.settleUpStrategy = settleUpStrategy;
        this.userRepository = userRepository;
        this.expenseUserRepository = expenseUserRepository;
        this.groupRepository = groupRepository;
        this.expenseRepository = expenseRepository;
    }

    public List<Transaction> settleUpUser(Long userId){
        /* what we need to do
          1) Fetch user details
          2) Get the list of expenses in which user is involved
          3) Iterate through all the expenses to know who owes what and who will receive what
          4) Use min and max heap algo to figure out the list of final transactions
          5) Return the list of transactions in which that particular user is involved in
         */
        Optional<User> opt=userRepository.findById(userId);
        if(opt.isEmpty()){
            throw new RuntimeException();
        }
        User user=opt.get();
        List<ExpenseUser> expenseUsers=expenseUserRepository.findAllByUser(user);// this will contain only that user
        List<Expense> expenses=new ArrayList<>();
        for(ExpenseUser e:expenseUsers){
            expenses.add(e.getExpense());
        }
        /*for(Expense e:expenses){
            List<ExpenseUser> users=expenseUserRepository.findAllByExpense(e);
        }*/
        // we will get example dinner expense we will get A: 100 paid the below data
        // Expense	User	Amount	Type
        //Dinner	A	1000	    PAID
        //Dinner	A	300	        OWES
        //Dinner	B	600	        OWES
        // so the alternative to this is sir added List<ExpenseUser> in the expense itself class itself

        List<Transaction> transactions=settleUpStrategy.settle(expenses);// this list of transaction will include other users as well

        List<Transaction> filteredTransactions=new ArrayList<>();
        for(Transaction transaction:transactions){
            if(transaction.getTo()==user || transaction.getFrom()==user){
                filteredTransactions.add(transaction);
            }
        }
        return filteredTransactions;
    }
    public List<Transaction> settleUpGroup(Long groupId){
        /* 1) Get the group details
           2) Get all the expenses that are part of that group
           3) Everything else same as above
         */
        Optional<Group> opt=groupRepository.findById(groupId);
        if(opt.isEmpty()){
            throw new RuntimeException();
        }
        Group group=opt.get();
        // we can also do this is also fine sir said the below
        // List<Expense> expenses=group.getExpenses();
        List<Expense> expenses=expenseRepository.findAllByGroup(group);
        List<Transaction> transactions=settleUpStrategy.settle(expenses);
        return transactions;// since it's a group everyone can see all the transactions no filtering is required here
    }
    // we did this because (List<Expense> expenses=expenseRepository.findAllByGroup(group);)
    // did the above because list<non primitive type> are fetched lazily not eagerly so we used this way but both are fine sir said


}
// in the settleUpUser() method we cant take List<Expense> from the frontend because i cant rely
// on frontend for all this data its just i need to figure it out from my database
// what do i need from frontend to check my database to get the list<expense> for that user in which he is involved in the expense that is send me the id
// so that from the user id i can find everything else from the database the list<expense> in which this user is involved from the db i will fetch it
