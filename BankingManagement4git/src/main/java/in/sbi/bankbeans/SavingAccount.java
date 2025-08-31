package in.sbi.bankbeans;

import java.util.Scanner;

import org.springframework.stereotype.Component;

@Component("saving")
public class SavingAccount extends BankAccount
{
	Scanner input=new Scanner(System.in);
	public void deposite()
	{
		//System.out.println("Available Balance "+super.balance);
		System.out.println("Enter Deposite Amount");
		double depositamount=Double.parseDouble(input.nextLine());
		if(depositamount>0)
		{
		balance+=depositamount;
			System.out.println("Deposit Success");		
		}
		else
			System.out.println("Enter a Valid Amount");
		System.out.println("Available Balace in Saving Account Rs: "+super.balance);
		
	}
	public void withdraw()
	{
		//System.out.println("Available Balance "+super.balance);
		System.out.println("Enter WithDraw Amount");
		double withdrawtamount=Double.parseDouble(input.nextLine());
		if(withdrawtamount<=super.balance)
		{
			super.balance-=withdrawtamount;
			System.out.println("Withdraw success");
		}
		else
			System.out.println("Insufficient Fund");
		System.out.println("Available Balace in Saving Account Rs: "+super.balance);
		
	}
	public void choice()
	{
		System.out.println("=== Saving Account ====");
		System.out.println("Available Balance "+super.balance);
		while(true)
		{
			System.out.println("1. Deposit\n2. Withdraw\n3. Exit");
			System.out.println("Choose An Option");
			int choice=Integer.parseInt(input.nextLine());
			switch(choice)
			{
			case 1:
				this.deposite();
			 break;
			case 2:
				this.withdraw();
				break;
			case 3:
				System.out.println("SuccessFully Exit");
				System.exit(0);
			 break;
			default :
				System.out.println("Choose a valid Option");
			}
		}
	}

}
