package in.sbi.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

@Configuration
@ComponentScan(basePackages = "in.sbi.bankbeans")
@ImportResource("in/sbi/cfgxml/Bankcfg.xml")
public class BankConfiguration 
{

}
