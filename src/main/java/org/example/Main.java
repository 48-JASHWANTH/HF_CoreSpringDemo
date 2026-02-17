package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Scanner sc = new Scanner(System.in);
//        Object obj = context.getBean("HelloBean");
//        HelloService obj = (HelloService)context.getBean("HelloBean");
//        HelloService hs = (HelloService)obj;
//        hs.sayHello();
//        String msg = (String)context.getBean("msg");
//        System.out.println("Message: "+msg);

        ExpenseTracker expenseTracker = (ExpenseTracker)context.getBean("expTra");
        System.out.println("Choose payment:1)UPI 2)CreditCard 3)DebitCard");
        System.out.print("Enter choice for payment:");
        int choice = sc.nextInt();
        String str;
        if(choice == 1){
            str = "upi";
        }else if(choice == 2){
            str = "cc";
        }else{
            str = "db";
        }
        System.out.println("Message Types:1)Email 2)Messanger 3)Whatsapp");
        System.out.print("Enter choice for notification:");
        int choice1 = sc.nextInt();
        String str1;
        if(choice1 == 1){
            str1 = "em";
        }else if(choice == 2){
            str1 = "ms";
        }else{
            str1 = "wh";
        }
        PaymentService paymentService = (PaymentService)context.getBean(str);
        NotificationService notificationService = (NotificationService)context.getBean(str1);

        expenseTracker.setPs(paymentService);
        expenseTracker.setNs(notificationService);
        expenseTracker.payRent(10000);
        expenseTracker.rechargeMobile(50000);
        expenseTracker.electricityBill(9000);
    }
}