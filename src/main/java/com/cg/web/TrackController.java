package com.cg.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Track;
import com.cg.repo.TrackRepository;

@RestController
@RequestMapping("/music/tracks")
public class TrackController {

    @Autowired
    private TrackRepository trackRepo;

    // POST → Add Track
    @PostMapping
    public ResponseEntity<String> addTrack(@RequestBody Track track) {
        trackRepo.save(track);
        return new ResponseEntity<>("Track Added", HttpStatus.CREATED);
    }

    // GET → All Tracks
    @GetMapping
    public ResponseEntity<List<Track>> getTracks() {
        return new ResponseEntity<>(trackRepo.findAll(), HttpStatus.OK);
    }

    // GET → Search by title
    @GetMapping("/search")
    public ResponseEntity<List<Track>> getTracksByTitle(@RequestParam String title) {
        return new ResponseEntity<>(trackRepo.findByTitle(title), HttpStatus.OK);
    }

    // GET → By ID
    @GetMapping("/{id}")
    public ResponseEntity<Object> getTrack(@PathVariable Long id) {
        Optional<Track> track = trackRepo.findById(id);

        if (track.isPresent()) {
            return new ResponseEntity<>(track.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Track not found", HttpStatus.NOT_FOUND);
        }
    }
}