package com.karrtech.NotesApplication.service;

import com.karrtech.NotesApplication.entity.Note;
import java.util.List;

public interface NoteService {
    Note createNote(String title, String content);

    List<Note> getAllNotes();

    Note getNoteById(Long id);

    void deleteNote(Long id);
}
