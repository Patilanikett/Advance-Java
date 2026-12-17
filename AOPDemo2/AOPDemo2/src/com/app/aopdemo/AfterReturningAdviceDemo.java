
package com.app.aopdemo;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.aopdemo.dao.AccountDAO;

public class AfterReturningAdviceDemo {

    public static void main(String[] args) {

        // Create Spring container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(DemoConfig.class);

        // Get the bean from Spring container
        AccountDAO theDAO =
                context.getBean("accountDAO", AccountDAO.class);

        // Call findAccounts() method
        List<Account> theAccounts = theDAO.findAccounts(false);

        // Display the accounts
        for (Account tempAccount : theAccounts) {
            System.out.println(tempAccount);
        }
        System.out.println("--------------");
        //Create A new Account
        Account myAccount = new Account("Mandar","Arasidha");
        theDAO.addAccount(myAccount, true);
        
        System.out.println("---------");
        boolean result = theDAO.doWork();
        System.out.println("Work completed :"+ result);
        
        // Close Spring container
        context.close();
    }
}
