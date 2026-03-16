package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility {
Faker f=new Faker();
//Generate random user
public String randomUsername() {
	return f.name().username();
}
//generate random password
public String randompasword() {
	return f.internet().password();
}
//Generate fullname
public String randomFullname() {
	return f.name().fullName();
}
//generate Emailaddress
public String randomEmailaddress() {
	return f.internet().emailAddress();
}
//Generate random phonenumber
public String randomPhoneNumber() {
	return f.phoneNumber().cellPhone();
}
}
