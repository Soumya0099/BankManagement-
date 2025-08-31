package in.sbi.bankbeans;

import java.util.Scanner;

import org.springframework.stereotype.Component;

@Component("current")
public class CurrentAccount extends BankAccount
{
	Scanner input=new Scanner(System.in);
	public void deposite()
	{
		//System.out.println("Available Balance"+super.balance);
		System.out.println("Enter Deposite Amount");
		double depositamount=Double.parseDouble(input.nextLine());
		if(depositamount>0)
		{
			super.balance+=depositamount;
			System.out.println("Deposite Success");
		}
		else
			System.out.println("Enter a Valid Amount");
		System.out.println("Available Balace in Current Account Rs: "+super.balance);
		
	}
	public void withdraw()
	{
		//System.out.println("Available Balance"+super.balance);
		System.out.println("Enter WithDraw Amount");
		double withdrawtamount=Double.parseDouble(input.nextLine());
		if(withdrawtamount<=super.balance)
		{
			super.balance-=withdrawtamount;
		}
		else
			super.balance=-(withdrawtamount-super.balance);
		System.out.println("WithDraw Success");
		System.out.println("Available Balace in Current Account Rs: "+super.balance);
		
	}
	public void choice()
	{
		System.out.println("=== Current Account ====");
		while(true)
		{
			System.out.println("Available Balance "+super.balance);
			System.out.println("Choose An Option");
			System.out.println("1. Deposite\n2. Withdraw\n3. Exit");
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
				System.out.println("Success Fully Exit");
				System.exit(0);
				break;
			default :
				System.out.println("Choose a valid Option");
			}
		}
	}

}
