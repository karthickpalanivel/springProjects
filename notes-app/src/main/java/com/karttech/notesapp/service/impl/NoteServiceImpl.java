package com.karttech.notesapp.service.impl;


import com.karttech.notesapp.entity.User;
import com.karttech.notesapp.repository.NoteRepository;
import com.karttech.notesapp.entity.Note;
import com.karttech.notesapp.repository.UserRepository;
import com.karttech.notesapp.service.NoteService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    @Override
    public Note createNote(Long userId, String title, String content) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = Note.builder()
                .title(title)
                .user(user)
                .content(content)
                .build();

        return noteRepository.save(note);
    }

    @Override
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @Override
    public Note getNoteById(Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
    }

    @Override
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
}