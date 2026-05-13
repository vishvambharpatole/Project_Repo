
package com.examples;

import java.util.Scanner;

public class App1 {
    public static void main(String [] args){
        System.out.println("Welcome");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Eid ");
        int eid= sc.nextInt();
        System.out.println("Enter Ename ");
        String ename= sc.next();
        System.out.println("Enter Salary ");
        double esal= sc.nextDouble();
        System.out.println("Employee Id = "+eid);
        System.out.println("Employee Name = "+ename);
        System.out.println("Employee salary = "+esal);

    }
}
