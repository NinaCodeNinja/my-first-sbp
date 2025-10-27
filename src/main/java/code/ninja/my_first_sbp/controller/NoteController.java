package code.ninja.my_first_sbp.controller;

import code.ninja.my_first_sbp.dto.NoteDto;
import code.ninja.my_first_sbp.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notes")
@Tag(name = "Notizenverwaltung", description = "Verwaltet die Notizen.")
public class NoteController {

    private final NoteService noteService;

    @Operation(summary = "Speichert eine Notiz",
            description = "Speichert den Titel und den Inhalt einer Notiz")
    @PostMapping
    public ResponseEntity<NoteDto> createNote(@RequestBody NoteDto newNote) {
        return ResponseEntity.ok(noteService.postNote(newNote));
    }

    @Operation(summary = "Lädt alle Notizen",
            description = "Lädt den Inhalt aller Notizen")
    @GetMapping
    public ResponseEntity<List<NoteDto>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }
}
