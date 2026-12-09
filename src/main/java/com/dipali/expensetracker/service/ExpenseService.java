package com.dipali.expensetracker.service;
import org.springframework.stereotype.Service;

import com.dipali.expensetracker.repository.ExpenseRepository;
import com.dipali.expensetracker.entity.Expense;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
	
private final ExpenseRepository  expenserepository;
public ExpenseService( ExpenseRepository  expenserepository) {
	this.expenserepository=expenserepository;
	//constructor injection
	
}
public Expense addExpense(Expense expense) {
	return expenserepository.save(expense);
}
public List<Expense>getAllExpense(){
	return
			expenserepository.findAll();
	
}
public Optional<Expense>
getExpenseById(Long id)
{
	return expenserepository.findById(id);
}
public Expense updateExpense(Long id, Expense newExpense) {

    Expense existingExpense = expenserepository.findById(id).orElseThrow();

    existingExpense.setTitle(newExpense.getTitle());
    existingExpense.setAmount(newExpense.getAmount());
    existingExpense.setCategory(newExpense.getCategory());

    return expenserepository.save(existingExpense);
}
public void deleteExpense(Long id) {
	expenserepository.deleteById(id);
	
}

}
