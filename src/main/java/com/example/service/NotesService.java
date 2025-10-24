package com.example.service;

import com.example.NotesApp;
import com.example.exception.NoteFileEmptyException;
import com.example.exception.NoteNotFoundException;

import java.io.*;
import java.util.*;

public class NotesService  {

    private File file;

    public NotesService(String filename) {
        this.file = new File(filename);
    }

    /**
     * Add a new note by appending a line to the file.
     */
    public void addNote(String text) throws IOException {
        Objects.requireNonNull(text, "Note text cannot be null");
        try (FileWriter fw = new FileWriter(file, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(text);
            bw.newLine();
        }
    }

    /**
     * Read and return all notes as a list of strings.
     */
    public List<String> listNotes() throws IOException {
        if (!file.exists()) {
            return Collections.emptyList();
        }

        List<String> notes = new ArrayList<>();
        try (FileReader fr = new FileReader(file);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                notes.add(line);
            }
        }
        return notes;
    }

    /**
     * View note by zero-based index.
     */
    public String viewNote(int index) throws IOException, NoteNotFoundException, NoteFileEmptyException {
        List<String> notes = listNotes();
        if (notes.isEmpty()) throw new NoteFileEmptyException("Notes file is empty.");
        if (index < 0 || index >= notes.size()) throw new NoteNotFoundException("No note at the given number.");
        return notes.get(index);
    }

    /**
     * Search notes for a keyword (case-insensitive) and return matches with index.
     */
    public List<NotesApp.IndexedNote> search(String keyword) throws IOException {
        String q = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT);
        List<String> notes = listNotes();
        List<NotesApp.IndexedNote> result = new ArrayList<>();
        for (int i = 0; i < notes.size(); i++) {
            String text = notes.get(i);
            if (text.toLowerCase(Locale.ROOT).contains(q))
                result.add(new NotesApp.IndexedNote(i, text));
        }
        return result;
    }

    /**
     * Edit an existing note (zero-based index) and overwrite the file with updated contents.
     */
    public void editNote(int index, String newText) throws IOException, NoteNotFoundException, NoteFileEmptyException {
        List<String> notes = listNotes();
        if (notes.isEmpty()) throw new NoteFileEmptyException("Notes file is empty.");
        if (index < 0 || index >= notes.size()) throw new NoteNotFoundException("No note at the given number.");
        notes.set(index, newText);
        writeAll(notes);
    }

    /**
     * Delete a note at zero-based index and overwrite the file.
     */
    public void deleteNote(int index) throws IOException, NoteNotFoundException, NoteFileEmptyException {
        List<String> notes = listNotes();
        if (notes.isEmpty()) throw new NoteFileEmptyException("Notes file is empty.");
        if (index < 0 || index >= notes.size()) throw new NoteNotFoundException("No note at the given number.");
        notes.remove(index);
        writeAll(notes);
    }

    /**
     * Replace the content of the file with the provided list of lines.
     */
    private void writeAll(List<String> lines) throws IOException {
        // Use FileWriter without append to overwrite the file.
        try (FileWriter fw = new FileWriter(file, false);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }
    }
}
