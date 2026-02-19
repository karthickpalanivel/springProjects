package com.karttech.notesapp.service;

import com.karttech.notesapp.entity.Note;

import java.util.List;

public interface NoteService {

    Note createNote(String title, String content);

    List<Note> getAllNotes();

    Note getNoteById(Long id);

    void deleteNote(Long id);
}