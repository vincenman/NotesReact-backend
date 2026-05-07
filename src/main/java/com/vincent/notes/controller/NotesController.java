package com.vincent.notes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vincent.notes.entity.Note;
import com.vincent.notes.repository.NotesRepository;


@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class NotesController {
	
	@Autowired
	NotesRepository nRepo;
	
	@GetMapping(value = "/notes", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Note>> readNotes() {
		List<Note> list = nRepo.findAll();

		list.forEach(note -> System.out.println("Debug Note: " + note));
		return new ResponseEntity<List<Note>>(nRepo.findAll(), HttpStatus.OK);
	}
}
















