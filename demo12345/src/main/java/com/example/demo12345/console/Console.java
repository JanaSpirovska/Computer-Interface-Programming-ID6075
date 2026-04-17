package com.example.demo12345.console;

import com.example.demo12345.model.Book;
import com.example.demo12345.service.LibraryBookService;
import org.springframework.boot.CommandLineRunner;

import java.util.Scanner;

public class Console implements CommandLineRunner {

    private LibraryBookService libraryBookService;
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) throws Exception {
        while(true) {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. List available books");
            System.out.println("2. Add book");
            System.out.println("3. Reserve book");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    libraryBookService.getAvailableBooks().forEach(book -> System.out.println("Book " + book.getTitle() + " by " + book.getAuthor()));
                    break;

                case 2:
                    return;

                default:
                    System.out.println("Invalid option...");
            }
        }
    }
}
