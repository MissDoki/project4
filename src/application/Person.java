package application;

public class Person {
private String firstName = null;
private String lastName = null;
private String adress = null;
private int pNumber;

public Person() {
}

public Person(String firstName, String lastName, String adress, int pNumber) {
	this.firstName = firstName;
	this.lastName = lastName;
	this.adress = adress;
	this.pNumber = pNumber;
}
public String getFirstName() {
	return firstName;
}
public void setFirstName(String firstName) {
	this.firstName = firstName;
}
public String getLastName() {
	return lastName;
}
public void setLastName(String lastName) {
	this.lastName = lastName;
}
public String getAdress() {
	return adress;
}
public void setAdress(String adress) {
	this.adress = adress;
}
public int getPNumber() {
	return pNumber;
}
public void setPNumber(int pNumber) {
	this.pNumber = pNumber;
}


}
