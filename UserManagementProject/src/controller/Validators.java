package controller;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Validators
{
	
	  static Scanner sc = new Scanner(System.in);
	  
		public static String validUserName() {

		    while (true) {
		    	
		    	
		        System.out.println("Enter User Name : ");

		        String name = sc.nextLine();
		    

		        if (Pattern.matches("[A-Za-z]+( [A-Za-z]+)*", name)) {
		            return name;
		        }

		        System.out.println("Invalid Name....!");
		    }
		}
		 public static  String validUserAddress() {
		    while (true) {
		        System.out.println("Enter Address : ");
		        String address = sc.nextLine();

		        if (Pattern.matches("[A-Za-z0-9 ,.-]+",  address)) {
		                

		            return address;
		        }

		        System.out.println("Invalid Address....!");
		    }
		}
		  public static long validUserMobileNo() {
		     boolean flag = true;
		     long mobileNo = 0;
		     while(flag) {
		    	 System.out.println("Enter Mobile Number : ");
		    	  mobileNo = sc.nextLong();
		    	 
		    	 if(mobileNo >= 6666666666l && mobileNo <= 9999999999l){
		    		 flag = false;
		     } else {
		    	 System.out.println("Invalid mobile number please try again...!");
		     }
		     }
		     return mobileNo;
			  }
		  
		  
			public  static  String validUserAadhar() {
		    	  sc.nextLine();  

		            while (true) {

		            System.out.println("Enter Aadhar Number : ");

		                String aadhaarId = sc.nextLine();

		                if (Pattern.matches("[2-9]{1}[0-9]{3} [0-9]{4} [0-9]{4}",aadhaarId))  //  [2-9]{1}[0-9]{3}[ ]{1}[0-9]{4}[ ]{1}[0-9]{4}
		                {
		                    return aadhaarId;
		                }

		                System.out.println("Invalid Aadhar Number....!");
		            }
		        }
			
			public	static String validUserPanCard() {
					while (true) {
						System.out.println("Enter PanCard No : ");
						String panNo = sc.next();
						

						if (Pattern.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}", panNo))  //  [A-Z]{5}[0-9]{4}[A-Z]{1}
						{   
							return panNo;
						}
						System.out.println("Invalid Pan Card....!");
					}
				}
			public static  String validUserEmail() {
				while (true) {
					System.out.println("Enter Email : ");
					String email = sc.next();
					sc.nextLine();
					
					if (Pattern.matches("[A-Za-z0-9_]+@[A-Za-z0-9-]+\\.[A-Za-z]{2,}",email)) {
						return email;
					}
					System.out.println("Invalid Email....!");
				}
	        }
	       
	}


	

