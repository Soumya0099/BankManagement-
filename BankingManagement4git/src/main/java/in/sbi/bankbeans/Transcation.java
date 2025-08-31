package in.sbi.bankbeans;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("transction")

public class Transcation 
{
	@Autowired
	@Qualifier("type")
	BankAccount account;
   public void saving()
   {
	   //System.out.println("Welcome to Banking World");
	   //BankAccount sa=new SavingAccount();
	  // sa.choice();
	   System.out.println("==> Welcome to Banking World <==");
	   account.choice();
   }
//   public void current()
//   {
//	   //System.out.println("Welcome to Banking World");
//	   BankAccount ca=new CurrentAccount();
//	   ca.choice(); 
//   }

	/*public static void main(String[] args)
	{
		System.out.println("==> Welcome to Banking World <==");
		System.out.println("Choose an Account Type ");
		Scanner sc=new Scanner(System.in);
		System.out.println("1. Saving Account\n2. Current Account");
		int accchoice=Integer.parseInt(sc.nextLine());
	    Transcation tobj=new Transcation();
		switch(accchoice)
		{
		case 1:
			tobj.saving();
		 break;
		case 2:
			tobj.current();
		 break;
		default :
			System.out.println("Choose a valid Option");
		}

	}*/
}
