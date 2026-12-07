package controller;

import java.util.InputMismatchException;

import java.util.Scanner;

import customException.UserInfoNotAvailableException;
import customException.UserNotFoundException;

import service.UserService;
import service.UserServiceImpl;

public class UserController 
{

 public static void main(String[] args) 
  {
	 Scanner scanner = new Scanner(System.in);
	 UserService userservice = new UserServiceImpl();
	 
	 boolean show = true;

     while (show) {
         System.out.println("=====================");
         System.out.println("***User Management***");
         System.out.println("=====================");
         System.out.println("1. Create User     ");
         System.out.println("2. Display User    ");
         System.out.println("3. Update user     ");
         System.out.println("4. Delete User     ");
         System.out.println("5. Exit            ");

         System.out.print("Enter choice: ");
         int choice =0;
         try {
 			choice = scanner.nextInt();  // exception
 		}catch(InputMismatchException e) {
 			System.out.println("U need to Enter Numerical Value!!!");
 			System.out.println(e);
 			System.out.println("===================================");
 			scanner.nextLine();
 		}
       
         switch (choice) {
         case 1:{
        	 userservice.createUser();
             break;
         }
         case 2:{
        	 try {
        	 userservice.displayUserInfo();
        	 }catch (UserInfoNotAvailableException e) {
        		  System.out.println(e.getMessage());
			}
             break;
         }
         case 3:{
        	  userservice.updateUserInfo();
              break;
         }
         case 4: {
        	 try {
        	 userservice.deleteUserInfo();
        	 }catch (UserNotFoundException e) {
        	System.out.println(e.getMessage());
        	e.printStackTrace();
				
			}
             break;
         }
         case 5: {
             show = false;
             System.out.println("Thank You...!");
             break;
         }
         default:
             System.out.println("Invalid Choice...!");
         }
     }
 }
}
         
