package com.ss05.controller;

import com.ss05.dto.ItemRequest;
import com.ss05.service.GenieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/genie")
@RequiredArgsConstructor
public class GenieController {

    private final GenieService genieService;


    @PostMapping("/create-item")
    public ResponseEntity<?> create(
            @Valid
            @RequestBody
            ItemRequest request){

        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(
                genieService.createItem(request)
        );
    }


    @PutMapping("/update-status/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id){

        return ResponseEntity.ok(
                genieService.updateStatus(id)
        );
    }


    @GetMapping("/random-advice")
    public ResponseEntity<?> advice(){

        return ResponseEntity.ok(
                genieService.randomAdvice()
        );
    }


    @GetMapping("/history")
    public ResponseEntity<?> history(){

        return ResponseEntity.ok(
                genieService.getHistory()
        );
    }

}
