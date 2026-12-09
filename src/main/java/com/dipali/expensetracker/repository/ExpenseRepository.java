package com.dipali.expensetracker.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.dipali.expensetracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
	
	 

}
