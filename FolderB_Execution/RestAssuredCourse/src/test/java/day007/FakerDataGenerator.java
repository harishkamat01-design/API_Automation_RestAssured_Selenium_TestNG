package day007;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class FakerDataGenerator 

{
	@Test
	void testGeneratefakedata()
	{
		
		Faker faker = new Faker();
		String fullname = faker.name().fullName();
		String firstname = faker.name().firstName();
		String lastname = faker.name().lastName();
		
		String username = faker.name().username();
		String password =faker.internet().password();
		
		String phonenumber = faker.phoneNumber().cellPhone();
		String emailaddress = faker.internet().safeEmailAddress();
	
		System.out.println("Full Name: " + fullname);
       System.out.println("First Name: " + firstname);
       System.out.println("Last Name: " + lastname);
       System.out.println("Username: " + username);
       System.out.println("Password: " + password);
       System.out.println("Phone Number: " + phonenumber);
       System.out.println("Email Address: " + emailaddress);
	   
	}
	
}
