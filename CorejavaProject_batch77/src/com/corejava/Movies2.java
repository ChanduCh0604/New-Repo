package com.corejava;

public class Movies2{

	static int movieid=0 ;
	String movieName;
	String heroName;
	int availableseats=10;

	final String theater_Name = "Raj Yuv Raj";
	static String NameofManagers = "Chandu";
	{
		System.out.println("------------------Enjoy the Movie------------------");
	}
	void displayMovieDetails() {
		System.out.println("Movie ID : "+movieid);
		System.out.println("Movie Name : "+movieName);
		System.out.println("Hero Name  : "+heroName);
		System.out.println("Available Seats : "+availableseats);
		System.out.println("Seat booked by This movie "+movieName);
	}
	public Movies2() {
		// TODO Auto-generated constructor stub
		movieid++;
	}
	
	void bookSeat() {
		int x = availableseats;
		availableseats--;
		int BookedSeats = x- availableseats;
		System.out.println("Booked Seats for this movie : "+BookedSeats);
	}
	void displayTherater() {
		System.out.println("Theater Name : "+theater_Name);
		System.out.println("Theater Manager : "+NameofManagers);
	}
	void changemanager() {
		System.out.println("Theater Name : "+theater_Name);
		System.out.println("Updated Manager : "+NameofManagers);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Movies2 m = new Movies2();
		m.movieName ="Pushpa";
		m.heroName = "Allu Arjun";
		m.displayTherater();
		m.displayMovieDetails();
		m.bookSeat();
		
		Movies2 m1 = new Movies2();
		m1.movieName ="RRR";
		m1.heroName = "NTR";
		m1.availableseats = 21;
		NameofManagers = "REDDY";
//		m1.displayTherater();
		m1.changemanager();
		m1.displayMovieDetails();
		m.bookSeat();
	}

}
