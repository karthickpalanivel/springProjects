package com.karrtech.NotesApplication.service.impl;

import com.karrtech.NotesApplication.entity.Note;
import com.karrtech.NotesApplication.repository.NoteRepository;
import com.karrtech.NotesApplication.service.NoteService;

import java.util.List;

public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    public NoteServiceImpl(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public Note createNote(String title, String content){
        Note note = Note.builder().title(title).content(content).build();
        return note;
    }

    @Override
    public List<Note> getAllNotes(){
        return noteRepository.findAll();
    }

    @Override
    public Note getNoteById(Long id){
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note note found"));

        return note;
    }

    @Override
    public void deleteNote(Long id){
        noteRepository.deleteById(id);
    }
}
