package com.yasu.bank_crud.repositories;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.yasu.bank_crud.models.Account;

@Repository
public interface TransactionRepository extends CrudRepository<Account, Long>{
	
	@Query("SELECT * from ACCOUNT WHERE name = :name")
	List<Account> findAccountsByName(String name);
	
	@Query("SELECT * from ACCOUNT WHERE id = :id")
	List<Account> findAccountById(Long id);
	
	@Query("SELECT * FROM account")
	List<Account> findAllAccounts();
	
	@Modifying
	@Query("UPDATE account SET amount = :amount WHERE id = :id")
	void setAmount(long id, BigDecimal amount);
}
