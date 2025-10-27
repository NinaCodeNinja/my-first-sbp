package code.ninja.my_first_sbp.service;

import code.ninja.my_first_sbp.dto.NoteDto;
import code.ninja.my_first_sbp.entities.Note;
import code.ninja.my_first_sbp.repo.NoteRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class NoteService {

    private final NoteRepo noteRepo;

    public List<NoteDto> getAllNotes() {
        return noteRepo.findAll().stream().map(note -> new NoteDto(note.getTitle(), note.getContent())).toList();
    }

    public NoteDto postNote(NoteDto noteDto) {
        Note note = new Note();
        note.setContent(noteDto.content());
        note.setTitle(noteDto.title());
        noteRepo.save(note);
        return new NoteDto(note.getTitle(), note.getContent());
    }
}
