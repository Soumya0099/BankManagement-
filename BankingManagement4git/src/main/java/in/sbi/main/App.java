package in.sbi.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sbi.bankbeans.Transcation;
import in.sbi.config.BankConfiguration;

public class App 
{
    public static void main(String[] args)
    {
        ApplicationContext ctx=new AnnotationConfigApplicationContext(BankConfiguration.class);
        Transcation t=ctx.getBean("transction",Transcation.class);
        t.saving();
    }
}
