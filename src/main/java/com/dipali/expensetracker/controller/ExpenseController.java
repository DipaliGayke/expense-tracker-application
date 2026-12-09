package com.dipali.expensetracker.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.dipali.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
 import com.dipali.expensetracker.entity.Expense;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;



@RestController
public class ExpenseController {
	private final ExpenseService expenseService;
	
	public ExpenseController(ExpenseService expenseService ) {
		this.expenseService=expenseService;
	}
	
@PostMapping("/expenses")
public Expense addExpense(@RequestBody Expense expense) {
	return
			expenseService.addExpense(expense);
}

	
@GetMapping("/expenses")
public List <Expense> getAllExpense(){
	return expenseService.getAllExpense();
	
}

@GetMapping("/expenses/{id}")
	public Expense getExpenseById(@PathVariable Long id) {
	return
		expenseService.getExpenseById(id).orElseThrow();
	}


@PutMapping("/expenses/{id}")
public Expense updateExpenses(@PathVariable Long id,
		@RequestBody Expense expense) {
	return expenseService.updateExpense(id,expense);
}

@DeleteMapping("/expenses/{id}")
public String deleteExpense(@PathVariable Long id) {
	expenseService.deleteExpense(id);
	
	return "Expense Deleted successfully!";
}

	@GetMapping("/test")
	public String test() {
		return " Expense tracker application is running!";
	}

}
 