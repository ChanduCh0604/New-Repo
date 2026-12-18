package com.corejava;

public class Librarynew {
	int bookid;
	String bookTitle;
	String authorName;
	static int availablecopies=15;
	static String libraryName;
	static String librarianName;
	{
		System.out.println("-------------------Library Details----------------------");
	}
	void displayBooks() {
		System.out.println("Book ID : "+bookid);
		System.out.println("Book Name : "+bookTitle);
		System.out.println("Author Name : "+authorName);
	}
	void librarydetails() {
		System.out.println("Library Name : "+libraryName);
		System.out.println("Librarian Name : "+librarianName);
	}
	void issueBook() {
		System.out.println("Available Copies  : "+availablecopies);
		availablecopies--; 
	}
	void changelibrarian() {
		System.out.println("Updated Librarian : "+librarianName);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Librarynew l= new Librarynew();
		l.bookid = 101;
		l.bookTitle="The Alchemist";
		l.authorName = "Paulo Coelho";
		libraryName = "City Central Library";;
		librarianName= "Anil Kumar";
		l.librarydetails();
		l.displayBooks();
		l.issueBook();
		
		Librarynew l1= new Librarynew();
		l1.bookid = 102;
		l1.bookTitle = "Wings of Fire";
		l1.authorName = "A.P.J. Abdul Kalam";
		libraryName = "City Central Library";
		l1.librarydetails();
		l1.displayBooks();
		l1.issueBook();
		
		Librarynew l2= new Librarynew();
		l2.bookid = 103;
		l2.bookTitle = "The Alchemist";
		l2.authorName = "Paulo Coelho";
		libraryName = "City Central Library";
		librarianName = "Chandu";
		l2.librarydetails();
		l2.changelibrarian();
		l2.displayBooks();	
		l2.issueBook();

	}

}
