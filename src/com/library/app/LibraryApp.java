package com.library.app;
import com.library.books.Library;
import com.library.staff.Librarian;

public class LibraryApp {
	public static void main(String[] args) {
		Library l = new Library();
		l.setLibraryName("Nehru Library");
		l.setTotalBooks(696969);
		Librarian li = new Librarian();
		li.setLibrarianName("Rahul Gandhi");
		li.setYearsOfExperience(29);
		l.showLibraryDetails();
		li.showLibrarianInfo();
	}

}
