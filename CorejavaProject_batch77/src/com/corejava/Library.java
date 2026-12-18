package com.corejava;

import java.awt.print.Book;

//13/08/26

class Books{
	int bookid;
	String bookTitle;
	String authorName;
	int availableCopies;
	String libraryName;
	String librarianName;
	
	void bookdetails() {
		System.out.println("Book Id : " + bookid+"\n"+"Book Name : "+bookTitle +"\n"+"Author Name : "+authorName+"Copies Available : "+availableCopies);
	}
	void librarydetails() {
		System.out.println("Library name : "+libraryName+"\n"+"Librarian Name : "+librarianName);
	}
	void changeLibrarian() {
		System.out.println("New Librarian : "+librarianName);
	}
}
public class Library {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Books b = new Books();
		b.bookid =49281;
		b.bookTitle="The Echoes of Tomorrow";
		b.authorName="Eleanor Vance";
		b.availableCopies=7;
		b.libraryName = "Central City Public Library";
		b.librarianName ="unknown";
		b.bookdetails();
		
		b.librarianName = "First Person";
		b.librarydetails();
		b.changeLibrarian();
	}

}
