package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManagementSystem pr = new ProductManagementSystem(50);
        while (true) {

            System.out.println("\n =========Product Management System================");
            System.out.println("1.Add Product");
            System.out.println("2.Display all Products");
            System.out.println("3.search Employee");
            System.out.println("4.update Employee");
            System.out.println("5.delete Employee");
            System.out.println("6.Find Most Expensive Employee");
            System.out.println("7.sort Products By Price");
            System.out.println("8.Exit");
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter product id: ");
                    int id = sc.nextInt();
                    System.out.println("Enter product name: ");
                    String name = sc.next();
                    System.out.println("Enter product price: ");
                    double price = sc.nextDouble();
                    pr.addProduct(new Product(id, name, price));
                    break;
                case 2:
                    pr.displayAll();
                    break;
                case 3:
                    System.out.println("Enter product id: ");
                    int sid = sc.nextInt();
                    pr.searchProduct(sid);
                    break;
                case 4:
                    System.out.println("Enter product id: ");
                    int newid = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter product name: ");
                    String  newname = sc.nextLine();
                    System.out.println("Enter product price: ");
                    double newprice = sc.nextDouble();
                    pr.updateProduct(newid, newname, newprice);
                    break;
                case 5:
                    System.out.println("Enter product id: ");
                    int delid = sc.nextInt();
                    pr.deleteProduct(delid);
                    break;
                case 6:
                    pr.findMostExpensive();
                    break;
                case 7:
                    pr.sortByPrice();
                    break;
                case 8:
                    System.out.println("Existing. GoodBye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");


            }


        }
    }
}
