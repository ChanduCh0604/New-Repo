package packege1;

import java.util.Scanner;

class MinimumAgeException extends Exception {
	public MinimumAgeException(String name) {
		super(name);
	}
}

class InvalidVoterException extends Exception {
	public InvalidVoterException(String name) {
		super(name);
	}
}

public class custom {

	String name;
	int age;
	String voterId;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name != null) {
			this.name = name;
		} else {
			throw new NullPointerException("name cannot be empty");
		}
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) throws MinimumAgeException {

		if (age > 18) {
			this.age = age;
		} else {
			throw new MinimumAgeException("Age must be greater than 18");
		}
	}

	public String getVoterId() {
		return voterId;
	}

	public void setVoterId(String voterId) throws InvalidVoterException {
		if (voterId != null && voterId.length() > 5 && voterId.length() < 8) {
			this.voterId = voterId;
		} else {
			throw new InvalidVoterException("Enter valid Voter Id");
		}

	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		custom c = new custom();
		try {

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter name : ");
			c.setName(sc.next());
			System.out.println("Enter Age : ");
			c.setAge(sc.nextInt());
			System.out.println("Enter VoterId : ");
			c.setVoterId(sc.next());

			// Print details if all validations pass
			System.out.println("\n--- Voter Registered Successfully ---");
			System.out.println("Name: " + c.getName());
			System.out.println("Age: " + c.getAge());
			System.out.println("Voter ID: " + c.getVoterId());
		} catch (Exception e) {
			e.printStackTrace();

		}

//		 System.out.println(name);

	}

}
