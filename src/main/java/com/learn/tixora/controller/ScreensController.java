package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.ScreensDto;
import com.learn.tixora.services.ScreensService;

@RestController
@RequestMapping("/screens")
@CrossOrigin
public class ScreensController {

    @Autowired
    private ScreensService screensService;

    @PostMapping
    public ResponseEntity<ScreensDto> addScreen(@RequestBody ScreensDto screensDto) {

        ScreensDto savedScreen = screensService.addScreen(screensDto);
        return new ResponseEntity<>(savedScreen, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScreensDto> getScreenById(@PathVariable Integer id) {

        return ResponseEntity.ok(screensService.getScreenById(id));
    }

    @GetMapping
    public ResponseEntity<List<ScreensDto>> getAllScreens() {

        return ResponseEntity.ok(screensService.getAllScreens());
    }

    @GetMapping("/{theatreId}/screens")
    public List<ScreensDto> getScreensByTheatre(@PathVariable Integer theatreId) {
        return screensService.getAllScreensByTheatre(theatreId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScreensDto> updateScreen(
            @RequestBody ScreensDto screensDto,
            @PathVariable Integer id) {

        return ResponseEntity.ok(screensService.updateScreen(screensDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteScreen(@PathVariable Integer id) {

        screensService.deleteScreen(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Screen deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
}