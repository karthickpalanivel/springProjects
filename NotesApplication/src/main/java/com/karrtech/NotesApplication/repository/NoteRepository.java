package com.karrtech.NotesApplication.repository;

import com.karrtech.NotesApplication.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {}
