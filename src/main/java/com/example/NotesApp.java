package com.example;

import com.example.exception.NoteFileEmptyException;
import com.example.exception.NoteNotFoundException;
import com.example.service.NotesService;

import java.io.*;
import java.util.*;

public class NotesApp {

    private static final String NOTES_FILE = "notes.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NotesService notesService = new NotesService(NOTES_FILE);

        System.out.println("Simple Notes Manager");
        System.out.println("--------------------");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter note text: ");
                        String note = scanner.nextLine().trim();
                        notesService.addNote(note);
                        System.out.println("Note added.");
                        break;
                    case "2":
                        List<String> notes = notesService.listNotes();
                        if (notes.isEmpty()) {
                            System.out.println("(No notes found.)");
                        } else {
                            System.out.println("Notes:");
                            for (int i = 0; i < notes.size(); i++) {
                                System.out.printf("%d. %s%n", i + 1, notes.get(i));
                            }
                        }
                        break;
                    case "3":
                        System.out.print("Enter note number to view: ");
                        int viewIndex = readIndex(scanner);
                        System.out.println("Note: " + notesService.viewNote(viewIndex - 1));
                        break;
                    case "4":
                        System.out.print("Enter search keyword: ");
                        String q = scanner.nextLine().trim();
                        List<IndexedNote> found = notesService.search(q);
                        if (found.isEmpty()) {
                            System.out.println("No matching notes.");
                        } else {
                            System.out.println("Matches:");
                            found.forEach(n -> System.out.printf("%d. %s%n", n.index + 1, n.text));
                        }
                        break;
                    case "5":
                        System.out.print("Enter note number to edit: ");
                        int editIndex = readIndex(scanner);
                        System.out.print("Enter new text: ");
                        String newText = scanner.nextLine().trim();
                        notesService.editNote(editIndex - 1, newText);
                        System.out.println("Note updated.");
                        break;
                    case "6":
                        System.out.print("Enter note number to delete: ");
                        int delIndex = readIndex(scanner);
                        System.out.print("Are you sure? (y/n): ");
                        String confirm = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
                        if (confirm.equals("y") || confirm.equals("yes")) {
                            notesService.deleteNote(delIndex - 1);
                            System.out.println("Note deleted.");
                        } else {
                            System.out.println("Delete cancelled.");
                        }
                        break;
                    case "7":
                        System.out.println("Exiting. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NoteNotFoundException | NoteFileEmptyException | IOException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException nfe) {
                System.out.println("Please enter a valid number.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Add note");
        System.out.println("2) List notes");
        System.out.println("3) View note");
        System.out.println("4) Search notes");
        System.out.println("5) Edit note");
        System.out.println("6) Delete note");
        System.out.println("7) Exit");
    }

    private static int readIndex(Scanner scanner) {
        String s = scanner.nextLine().trim();
        return Integer.parseInt(s);
    }

    // A small helper data class for search results
    public static class IndexedNote {
        final int index;
        final String text;

       public IndexedNote(int index, String text) {
            this.index = index;
            this.text = text;
        }
    }
}