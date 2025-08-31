package in.sbi.bankbeans;

import org.springframework.stereotype.Component;

@Component("bankaccount")
public abstract class BankAccount 
{
    double balance=10000;
	
	public abstract void deposite();
	public abstract void withdraw();
	public abstract void choice();
	

}
