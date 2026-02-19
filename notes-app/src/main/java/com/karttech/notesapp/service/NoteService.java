package com.karttech.notesapp.service;

import com.karttech.notesapp.entity.Note;

import java.util.List;

public interface NoteService {

    public Note createNote(Long userId, String title, String content);

    List<Note> getAllNotes();

    Note getNoteById(Long id);

    void deleteNote(Long id);
}