package org.example.votingapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.votingapp.dto.VoterRequest;
import org.example.votingapp.model.Voter;
import org.example.votingapp.service.VoterService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/voters")
@RequiredArgsConstructor
public class VoterController {

    private final VoterService voterService;

    @PostMapping
    public Voter create(@Valid @RequestBody VoterRequest request) {
        return voterService.create(request.getName());
    }

    @PostMapping("/{id}/block")
    public void block(@PathVariable Long id) {
        voterService.block(id);
    }

    @PostMapping("/{id}/unblock")
    public void unblock(@PathVariable Long id) {
        voterService.unblock(id);
    }
}
