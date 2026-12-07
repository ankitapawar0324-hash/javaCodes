package service;

import java.util.InputMismatchException;
import java.util.Scanner;

import controller.Validators;
import customException.UserInfoNotAvailableException;
import customException.UserNotFoundException;

import model.Constant;
import model.User;

public class UserServiceImpl implements UserService 
{
	
	Scanner sc = new Scanner(System.in);
	User[] user = new User[Constant.maxSize];

	@Override
	public void createUser() {
		
     System.out.println("Enter Number you need to create User : ");
      int num = 0;
      try {

	    num = sc.nextInt();
	     sc.nextLine();

	      for (int i = 0; i < num; i++) {

	            User user1 = new User();

	             int uId = (int)(Math.random() * Math.pow(10, 4));

	               user1.setuId(uId);

	             System.out.println("Your User ID Is : " + uId);

	                // User Name
//	              System.out.println("Enter User Name : ");
	                user1.setuName(Validators.validUserName());

	                // Address
//	      	      System.out.println("Enter Address : ");
	                user1.setAddress(Validators.validUserAddress());

	                // Mobile Number
//	      	      System.out.println("Enter Mobile No : ");
	                user1.setMobileNo(Validators.validUserMobileNo());

	                // Aadhar Card Number
//	      	      System.out.println("Enter Aadhar Card : ");
	                user1.setAadharCard(Validators.validUserAadhar());

	                // PAN Card Number
//	      	      System.out.println("Enter Pan Card : ");
	                user1.setPanCard(Validators.validUserPanCard());

	                // Email
//	      	      System.out.println("Enter Email : ");
	                user1.setEmail(Validators.validUserEmail());

	                user[i] = user1;   // array object   : User object 

	                System.out.println("User Created...!!!");
	            }

	        } catch (InputMismatchException e) {

	            System.out.println("You need to enter number");
	            e.printStackTrace();
	        }
	    }
		
		
	@Override
	public void displayUserInfo() throws UserInfoNotAvailableException
	{
		//  System.out.println("Display User Information :");
		  
		     boolean found = false;
			    for (int i = 0; i < user.length; i++) {

			       if (user[i] != null) {

			           System.out.println(user[i]);
			           found = true;
			        }
			    }
			    if (!found) {

			        throw new UserInfoNotAvailableException("User Info Not Available...!");
			               
			    }
			}
			
		
	@Override
	public void updateUserInfo() 
	{
	 System.out.println("Enter User ID : ");
	 try {
	  int uId = sc.nextInt();

	   for (User user1 : user)  {
       
	  if (user1 != null && user1.getuId() == uId)
	  {
            System.out.println("============================");
		    System.out.println("----Update User Details-----");
            System.out.println("=============================");
	        System.out.println("1. Update Name");
		    System.out.println("2. Update Address");
		    System.out.println("3. Update Mobile Number");
		    System.out.println("4. Update Email");

		    System.out.println("Enter Your Choice : ");

		       int choice = sc.nextInt();

		       switch (choice) {

		        case 1:{        

		          user1.setuName(Validators.validUserName());

		          System.out.println("Name Updated Successfully");

		              break;
		        }

		         case 2: {

		            user1.setAddress(Validators.validUserAddress());

		            System.out.println("Address Updated Successfully");

		              break;
		         }
		         
		         case 3: {

		             user1.setMobileNo(Validators.validUserMobileNo());

		             System.out.println("Mobile Number Updated Successfully");

		                break;
		         }
		         
		         case 4: {

		             user1.setEmail(Validators.validUserEmail());

		             System.out.println("Email Updated Successfully");

		                break;
		               }

		                default:

		                    System.out.println("Invalid Choice");
		               }
		                break;
                     }
                   }

             } catch (InputMismatchException e) {

             System.out.println("You need to enter number");
             e.printStackTrace();
             sc.nextLine();
             }
             }
        
    @Override
	public void deleteUserInfo() throws UserNotFoundException
	{
		   
		  System.out.println("Enter User ID : ");

		    int uId = sc.nextInt();

		    boolean found = false;

		    for (int i = 0; i < user.length; i++) {

		        if (user[i] != null && user[i].getuId() == uId) {

		            user[i] = null;

		            found = true;

		            System.out.println("User Deleted Successfully");

		            break;
		        }
		    }

		    if (!found) {

		      throw new UserNotFoundException("User Not Found...!");
		    }
		}
	}
	


