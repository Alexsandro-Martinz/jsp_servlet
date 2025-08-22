package services;

import models.Account;

public class AccountService {
	public static Account authenticate(String username, String password) {
		
		Account account = null;
		
		if (is_null_or_blank(username) || is_null_or_blank(password)) {
			return account;
		}
		
		if (username.equals("admin") && password.equals("admin")) {
			account = new Account();
			account.setUsername(username);
		}
		
		return account;
	}
	
	private static boolean is_null_or_blank(String value) {
		return value.isBlank() || value == null;
	}
}
