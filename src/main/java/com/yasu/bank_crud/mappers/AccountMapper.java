package com.yasu.bank_crud.mappers;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.yasu.bank_crud.models.Account;

public class AccountMapper implements RowMapper<Account>{

	@Override
	public Account mapRow(ResultSet rs, int rowNum) throws SQLException {
		Account a = new Account();
		int id = rs.getInt("id");
		String name = rs.getString("name");
		BigDecimal amount = rs.getBigDecimal("amount");
		
		a.setId(id);
		a.setName(name);
		a.setAmount(amount);
		
		return a;
	}
	
}
