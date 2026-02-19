package com.karttech.notesapp.controller;

import com.karttech.notesapp.dto.NoteRequest;
import com.karttech.notesapp.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.karttech.notesapp.entity.Note;

import java.util.List;

@RestController
@RequestMapping("/notes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    public Note createNote(@Valid @RequestBody NoteRequest request){
        return noteService.createNote(
                request.getUserId(),
                request.getTitle(),
                request.getContent()
        );
    }

    @GetMapping
    public List<Note> getAllNotes(){
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable Long id){
        return noteService.getNoteById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id){
        noteService.deleteNote(id);
    }

}
