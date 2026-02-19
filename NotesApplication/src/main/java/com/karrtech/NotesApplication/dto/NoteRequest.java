package com.karrtech.NotesApplication.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequest {

    @NotBlank(message = "Title must not be empty")
    private String title;

    private String content;
}
