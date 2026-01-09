package org.example.votingapp.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.votingapp.dto.MultiVoteRequest;
import org.example.votingapp.dto.VoteRequest;
import org.example.votingapp.service.VotingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/votes")
@RequiredArgsConstructor
public class VoteController {

    private final VotingService votingService;

    @PostMapping
    public void vote(@Valid @RequestBody VoteRequest request) {
        votingService.vote(request);
    }

    @PostMapping("/multiple")
    public void voteMultiple(@Valid @RequestBody MultiVoteRequest request) {
        votingService.voteMultiple(request);
    }
}
