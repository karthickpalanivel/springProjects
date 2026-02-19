package com.karttech.notesapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NoteRequest {

    @NotBlank(message = "Title must not be empty")
    private String title;

    private String content;

    @NotNull
    private Long userId;
}
