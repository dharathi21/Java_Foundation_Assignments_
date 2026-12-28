
package com.customer.main;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("TASK 1: HASHSET");

        Customer c1 = new Customer(
                1, "Anu", "ANU@gmail.com");

        Customer c2 = new Customer(
                2, "Anu", " anu@gmail.com ");

        Customer c3 = new Customer(
                3, "Ravi", "ravi@gmail.com");

        Set<Customer> customers = new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);

        for (Customer c : customers) {
            System.out.println(c);
        }

        System.out.println("Total unique customers: "
                + customers.size());
        System.out.println("\nTASK 2: RECORD");

        CustomerRecord r1 = new CustomerRecord(
                1, "Anu", "ANU@gmail.com");

        CustomerRecord r2 = new CustomerRecord(
                2, "Anu", "anu@gmail.com");

        System.out.println("Record 1: " + r1);
        System.out.println("Record 2: " + r2);

        System.out.println("Equals: " + r1.equals(r2));

        System.out.println("Same hash code: "
                + (r1.hashCode() == r2.hashCode()));

        System.out.println("\nTASK 3: STRING METHODS");

        String name = "  Dharathi C  ";

        System.out.println("Trim: "
                + StringUtils.trimText(name));

        System.out.println("Normalize: "
                + StringUtils.normalize(" TEST@GMAIL.COM "));

        String[] parts =
                StringUtils.splitName("Dharathi C");

        System.out.println("First name: " + parts[0]);
        System.out.println("Last name: " + parts[1]);

        System.out.println("Masked phone: "
                + StringUtils.maskPhone("9876543210"));


        System.out.println("\nSTRING IMMUTABILITY");

        String original = "Hello";

        String modified = original.concat(" Java");

        System.out.println("Original: " + original);
        System.out.println("Modified: " + modified);



        System.out.println("\nSTRING CONSTANT POOL");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);

        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));


        System.out.println("\nTASK 4: NOTIFIER");

        Notifier email = new EmailNotifier();

        email.showStatus();
        email.send("Welcome to CRM");

        Notifier sms = new SmsNotifier();

        sms.showStatus();
        sms.send("Your OTP is 1234");


        System.out.println("\nTASK 5: MARKER INTERFACE");

        Customer customer = new Customer(
                4, "Kumar", "kumar@gmail.com");

        if (customer instanceof Auditable) {
            System.out.println(
                    "Customer supports auditing");
        }


        System.out.println("\nFUNCTIONAL INTERFACE");

        CustomerProcessor processor = c -> {
            System.out.println(
                    "Processing customer: " + c);
        };

        processor.process(customer);
    }
}
