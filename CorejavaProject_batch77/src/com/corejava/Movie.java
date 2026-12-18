package com.corejava;
class Movies{
	static int count =0;
	String MovieName;
	int releasedYear;
	float ticketprice;
	
	void show() {
		System.out.println("Movie Name : "+MovieName+"\n"+"Released Year : "+releasedYear+"\n"+"Ticket Price :  "+ticketprice);
	}
	Movies(){
		count++;
	}
}
public class Movie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Movies m = new Movies();
		m.MovieName = "saalar";
		m.releasedYear = 2024;
		m.ticketprice= 250.6f;
		m.show();
		System.out.println("-------------------------------------");
		Movies m1 = new Movies();
		m1.MovieName = "Devara";
		m1.releasedYear = 2025;
		m1.ticketprice= 300.6f;
		m1.show();
		System.out.println("-------------------------------------");
		Movies m2 = new Movies();
		m2.MovieName = "RRR";
		m2.releasedYear = 2025;
		m2.ticketprice= 150.6f;
		m2.show();
		System.out.println("Total objects : "+Movies.count);

	}

}
